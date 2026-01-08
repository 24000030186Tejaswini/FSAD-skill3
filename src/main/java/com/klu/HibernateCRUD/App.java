package com.klu.HibernateCRUD;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Product;
public class App {
    public static void main(String[] args) {
        // ---------------- CREATE (ADD MULTIPLE PRODUCTS) ----------------
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(new Product("Laptop", "HP", 60000, 5));
        session.save(new Product("Phone", "Samsung", 30000, 10));
        session.save(new Product("Tablet", "Samsung", 25000, 7));
        session.save(new Product("Mouse", "Logitech", 1200, 25));
        session.save(new Product("Keyboard", "Logitech", 3500, 15));
        session.save(new Product("Monitor", "LG", 14000, 8));
        session.save(new Product("Charger", "Samsung", 1200, 40));
        session.save(new Product("Headset", "Sony", 4500, 12));
        tx.commit();
        session.close();
        System.out.println("Multiple products inserted successfully!");
        // ---------------- READ ----------------
        session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, 1); // change ID if needed
        if (product != null) {
            System.out.println("Fetched Product: " + product.getName());
        }
        session.close();
        // ---------------- UPDATE ----------------
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        Product updateProduct = session.get(Product.class, 1);
        if (updateProduct != null) {
            updateProduct.setPrice(58000);   }
        tx.commit();
        session.close();
        // ---------------- DELETE ----------------
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        Product deleteProduct = session.get(Product.class, 2);
        if (deleteProduct != null) {
            session.delete(deleteProduct);
        }
        tx.commit();
        session.close();
        System.out.println("CRUD operations completed successfully"); }
}



