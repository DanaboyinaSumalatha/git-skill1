package com.inventory;

import com.inventory.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HQLExample {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // DELETE query
        Query query = session.createQuery(
                "delete from Product where quantity < 15"
        );

        int rows = query.executeUpdate();

        System.out.println("Rows Deleted: " + rows);

        tx.commit();
        session.close();
        factory.close();
    }
}
