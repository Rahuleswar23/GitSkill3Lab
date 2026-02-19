package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert Sample Data
        dao.saveProduct(new Product("Laptop", "Electronics", 60000, 10));
        dao.saveProduct(new Product("Mobile", "Electronics", 20000, 15));
        dao.saveProduct(new Product("TV", "Electronics", 40000, 5));
        dao.saveProduct(new Product("Mouse", "Accessories", 500, 50));
        dao.saveProduct(new Product("Keyboard", "Accessories", 1500, 30));

        System.out.println("---- SORT ASC ----");
        dao.sortByPriceAsc();

        System.out.println("---- SORT DESC ----");
        dao.sortByPriceDesc();

        System.out.println("---- SORT BY QUANTITY ----");
        dao.sortByQuantityDesc();

        System.out.println("---- PAGINATION FIRST 3 ----");
        dao.paginationFirst3();

        System.out.println("---- PAGINATION NEXT 3 ----");
        dao.paginationNext3();

        System.out.println("---- COUNT ----");
        dao.countProducts();

        System.out.println("---- COUNT AVAILABLE ----");
        dao.countAvailableProducts();

        System.out.println("---- MIN MAX ----");
        dao.minMaxPrice();

        System.out.println("---- FILTER PRICE 1000 to 50000 ----");
        dao.filterByPrice(1000, 50000);

        System.out.println("---- NAME STARTS WITH 'M' ----");
        dao.nameStartsWith("M");
    }
}