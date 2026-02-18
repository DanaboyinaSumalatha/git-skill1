package com.inventory;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.inventory.entity.Product;

public class HibernateInventory {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

        // Insert sample products (NO ID here)

        Product p1 = new Product("Laptop", 72000.0, 8, "Gaming Laptop");
        Product p2 = new Product("Mobile", 25000.0, 15, "Android Phone");
        Product p3 = new Product("Headphones", 2000.0, 20, "Wireless Headphones");
        Product p4 = new Product("Keyboard", 1500.0, 10, "Mechanical Keyboard");

        session.persist(p1);
        session.persist(p2);
        session.persist(p3);
        session.persist(p4);

        tx.commit();

        System.out.println("Data inserted successfully!");

        session.close();
        factory.close();
    }
}
