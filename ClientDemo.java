package com.demo.client;

import com.demo.entity.CustomerAccount;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(CustomerAccount.class)
                .buildSessionFactory();

        Session session = factory.getCurrentSession();

        try {
            System.out.println("Starting ClientDemo...");

            // I. Insert a new record into the database.
            System.out.println("--- Inserting a new record ---");
            CustomerAccount newAccount = new CustomerAccount("Alice Smith", "Premium Account", new Date(), "ACTIVE", 5000.0);

            session.beginTransaction();
            session.save(newAccount);
            session.getTransaction().commit();

            Long generatedId = newAccount.getId();
            System.out.println("Inserted Account successfully with ID: " + generatedId);
            System.out.println("Account Details: " + newAccount);

            // II. Update fields such as Name or Status based on the ID.
            System.out.println("\n--- Updating Name and Status for ID: " + generatedId + " ---");
            
            session = factory.getCurrentSession();
            session.beginTransaction();

            CustomerAccount accountToUpdate = session.get(CustomerAccount.class, generatedId);
            
            if (accountToUpdate != null) {
                System.out.println("Before update: " + accountToUpdate);
                
                accountToUpdate.setName("Alice Cooper");
                accountToUpdate.setStatus("INACTIVE");
                
                session.getTransaction().commit();
                
                System.out.println("Account updated successfully.");
                System.out.println("After update: " + accountToUpdate);
            } else {
                System.out.println("Account with ID " + generatedId + " not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            factory.close();
            System.out.println("Finished running ClientDemo.");
        }
    }
}
