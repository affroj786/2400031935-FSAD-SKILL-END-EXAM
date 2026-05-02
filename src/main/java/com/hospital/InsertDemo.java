package com.hospital;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure();

        cfg.addAnnotatedClass(Hospital.class);

        SessionFactory factory = cfg.buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        Hospital h = new Hospital();

        h.setId(100);
        h.setName("Apollo");
        h.setDescription("Heart Care");
        h.setDuration("6 Months");
        h.setFees(50000);

        session.save(h);

        tx.commit();

        System.out.println("Record Inserted Successfully");

        session.close();
        factory.close();
    }
}