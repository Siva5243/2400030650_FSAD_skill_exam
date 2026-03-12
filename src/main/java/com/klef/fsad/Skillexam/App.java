package com.klef.fsad.Skillexam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration().configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

    
        Transaction tx = session.beginTransaction();

        Payment p = new Payment();
        p.setId(1);
        p.setName("Siva");
        p.setDate("2026-03-12");
        p.setStatus("Success");
        p.setAmount(3000);

        session.save(p);

        tx.commit();
        System.out.println("Record Inserted");

    
        session.beginTransaction();

        Query q = session.createQuery("delete from Payment where id=:pid");
        q.setParameter("pid",1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Deleted Rows: " + result);

        session.close();
        sf.close();
    }
}