package com.inventory.dao;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProductDAO {

    // INSERT
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(product);
        tx.commit();
        session.close();
    }

    // SORT ASC
    public void sortByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class)
                .getResultList();

        list.forEach(p ->
                System.out.println(p.getId()+" "+p.getName()+" "+p.getPrice()));
        session.close();
    }

    // SORT DESC
    public void sortByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class)
                .getResultList();

        list.forEach(p ->
                System.out.println(p.getId()+" "+p.getName()+" "+p.getPrice()));
        session.close();
    }

    // SORT BY QUANTITY
    public void sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class)
                .getResultList();

        list.forEach(p ->
                System.out.println(p.getId()+" "+p.getName()+" "+p.getQuantity()));
        session.close();
    }

    // PAGINATION FIRST 3
    public void paginationFirst3() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("FROM Product", Product.class)
                .setFirstResult(0)
                .setMaxResults(3)
                .getResultList();

        list.forEach(p -> System.out.println(p.getId()+" "+p.getName()));
        session.close();
    }

    // PAGINATION NEXT 3
    public void paginationNext3() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Product> list = session.createQuery("FROM Product", Product.class)
                .setFirstResult(3)
                .setMaxResults(3)
                .getResultList();

        list.forEach(p -> System.out.println(p.getId()+" "+p.getName()));
        session.close();
    }

    // COUNT PRODUCTS
    public void countProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Long count = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class)
                .getSingleResult();

        System.out.println("Total Products: " + count);
        session.close();
    }

    // COUNT WHERE QUANTITY > 0
    public void countAvailableProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Long count = session.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0",
                Long.class).getSingleResult();

        System.out.println("Available Products: " + count);
        session.close();
    }

    // MIN MAX PRICE
    public void minMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Object[] result = session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p",
                Object[].class).getSingleResult();

        System.out.println("Min Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);
        session.close();
    }// PRICE RANGE
    public void filterByPrice(double min, double max) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "FROM Product WHERE price BETWEEN :min AND :max",
                Product.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .getResultList();

        list.forEach(p ->
                System.out.println(p.getName()+" "+p.getPrice()));
        session.close();
    }

    // LIKE STARTS WITH
    public void nameStartsWith(String prefix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Product> list = session.createQuery(
                "FROM Product WHERE name LIKE :prefix",
                Product.class)
                .setParameter("prefix", prefix + "%")
                .getResultList();

        list.forEach(p -> System.out.println(p.getName()));
        session.close();
    }
}