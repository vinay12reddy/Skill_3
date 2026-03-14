package com.inventory.Skill_3;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert Products
        session.save(new Product("Laptop","Electronics",60000,5));
        session.save(new Product("Mouse","Accessories",500,20));
        session.save(new Product("Keyboard","Accessories",1500,10));
        session.save(new Product("Phone","Electronics",30000,8));
        session.save(new Product("Monitor","Electronics",12000,6));

        tx.commit();

        // HQL Query - Sorting
        Query<Product> query =
                session.createQuery("from Product order by price asc", Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by price:");

        for(Product p : products) {
            System.out.println(p.getName() + " : " + p.getPrice());
        }

        // Aggregate Function
        Query<Long> countQuery =
                session.createQuery("select count(*) from Product", Long.class);

        Long count = countQuery.uniqueResult();

        System.out.println("Total Products = " + count);

        session.close();
    }
}