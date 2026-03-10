package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // ── Operation I: Insert ──────────────────────────────
        System.out.println("--- INSERT ---");

        Vehicle v = new Vehicle();
        v.setName("Tesla Model 3");
        v.setDescription("Electric sedan with autopilot");
        v.setDate(new Date());
        v.setStatus("Active");

        Session s1 = factory.openSession();
        Transaction t1 = s1.beginTransaction();
        s1.persist(v);
        t1.commit();
        s1.close();

        System.out.println("Vehicle inserted! ID = " + v.getId());

        // ── Operation II: Update by ID ───────────────────────
        System.out.println("--- UPDATE ---");

        Session s2 = factory.openSession();
        Transaction t2 = s2.beginTransaction();

        Vehicle existing = s2.get(Vehicle.class, v.getId());
        existing.setName("Tesla Model 3 LR");
        existing.setStatus("Sold");

        s2.merge(existing);
        t2.commit();
        s2.close();

        System.out.println("Vehicle updated! Name = " + existing.getName()
                         + ", Status = " + existing.getStatus());

        factory.close();
    }
}