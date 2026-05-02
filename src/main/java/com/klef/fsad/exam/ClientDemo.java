package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        // Insert a new record
        Hospital h = new Hospital();
        h.setName("City Hospital");
        h.setDescription("A general hospital");
        h.setDate(new Date());
        h.setStatus("Active");
        h.setLocation("Downtown");

        session.save(h);
        session.getTransaction().commit();

        System.out.println("Inserted record with ID: " + h.getId());

        // View the record based on ID
        Hospital h2 = session.get(Hospital.class, h.getId());
        if (h2 != null) {
            System.out.println("Hospital Details:");
            System.out.println("ID: " + h2.getId());
            System.out.println("Name: " + h2.getName());
            System.out.println("Description: " + h2.getDescription());
            System.out.println("Date: " + h2.getDate());
            System.out.println("Status: " + h2.getStatus());
            System.out.println("Location: " + h2.getLocation());
        } else {
            System.out.println("Record not found");
        }

        session.close();
        factory.close();
    }
}