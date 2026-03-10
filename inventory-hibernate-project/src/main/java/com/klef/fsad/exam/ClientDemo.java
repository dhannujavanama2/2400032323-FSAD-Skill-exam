
package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Laptop");
        inv.setDate(new Date());
        inv.setStatus("Available");

        session.save(inv);
        System.out.println("Record Inserted");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        Inventory obj = session.get(Inventory.class,1);
        if(obj != null){
            session.delete(obj);
            System.out.println("Record Deleted");
        }

        tx2.commit();
        session.close();
        sf.close();
    }
}
