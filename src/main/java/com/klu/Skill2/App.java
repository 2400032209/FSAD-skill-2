package com.klu.Skill2;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.product;
import com.klu.util.hibernateutil;

public class App {

    public static void main(String[] args) {

        // INSERT
        Session session = hibernateutil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        product p1 = new product("Laptop", "Dell i5", 55000, 10);
        product p2 = new product("Phone", "Samsung Galaxy", 25000, 20);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        // RETRIEVE
        Session session2 = hibernateutil.getSessionFactory().openSession();
        product product = session2.get(product.class, 1);
        System.out.println("Product Name: " + product.getName());
        session2.close();

        // UPDATE
        Session session3 = hibernateutil.getSessionFactory().openSession();
        Transaction tx2 = session3.beginTransaction();

        product updateproduct = session3.get(product.class, 1);
        updateproduct.setPrice(60000);
        updateproduct.setQuantity(8);

        session3.update(updateproduct);
        tx2.commit();
        session3.close();

        // DELETE
        Session session4 = hibernateutil.getSessionFactory().openSession();
        Transaction tx3 = session4.beginTransaction();

        product deleteproduct = session4.get(product.class, 2);
        session4.delete(deleteproduct);

        tx3.commit();
        session4.close();
    }
}