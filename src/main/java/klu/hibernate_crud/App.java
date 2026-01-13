

package klu.hibernate_crud;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Product.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        /* ------------------------------------------------
           2. INSERT 5–8 PRODUCTS
        ------------------------------------------------ */
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 75000, 10));
        session.save(new Product("Mouse", "Electronics", 1200, 50));
        session.save(new Product("Keyboard", "Electronics", 3500, 25));
        session.save(new Product("Monitor", "Electronics", 15000, 12));
        session.save(new Product("Chair", "Furniture", 5000, 8));
        session.save(new Product("Table", "Furniture", 12000, 5));
        session.save(new Product("Pen", "Stationery", 20, 100));

        tx.commit();

        /* ------------------------------------------------
           3. SORT BY PRICE
        ------------------------------------------------ */
        System.out.println("\nProducts sorted by price (ASC):");
        session.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        System.out.println("\nProducts sorted by price (DESC):");
        session.createQuery(
                "FROM Product p ORDER BY p.price DESC", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        /* ------------------------------------------------
           4. SORT BY QUANTITY (HIGHEST FIRST)
        ------------------------------------------------ */
        System.out.println("\nProducts sorted by quantity (DESC):");
        session.createQuery(
                "FROM Product p ORDER BY p.quantity DESC", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName() + " " + p.getQuantity()));

        /* ------------------------------------------------
           5. PAGINATION
        ------------------------------------------------ */
        System.out.println("\nFirst 3 products:");
        Query<Product> q1 = session.createQuery("FROM Product", Product.class);
        q1.setFirstResult(0);
        q1.setMaxResults(3);
        q1.list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nNext 3 products:");
        Query<Product> q2 = session.createQuery("FROM Product", Product.class);
        q2.setFirstResult(3);
        q2.setMaxResults(3);
        q2.list().forEach(p -> System.out.println(p.getName()));

        /* ------------------------------------------------
           6. AGGREGATE FUNCTIONS
        ------------------------------------------------ */
        Long totalProducts =
                session.createQuery("SELECT COUNT(p) FROM Product p", Long.class)
                        .getSingleResult();
        System.out.println("\nTotal products: " + totalProducts);

        Long availableProducts =
                session.createQuery(
                        "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0",
                        Long.class).getSingleResult();
        System.out.println("Products with quantity > 0: " + availableProducts);

        List<Object[]> countByDesc =
                session.createQuery(
                        "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
                        Object[].class).list();
        System.out.println("\nCount grouped by description:");
        for (Object[] row : countByDesc) {
            System.out.println(row[0] + " : " + row[1]);
        }

        Object[] minMax =
                session.createQuery(
                        "SELECT MIN(p.price), MAX(p.price) FROM Product p",
                        Object[].class).getSingleResult();
        System.out.println("\nMin price: " + minMax[0]);
        System.out.println("Max price: " + minMax[1]);

        /* ------------------------------------------------
           7. GROUP BY DESCRIPTION
        ------------------------------------------------ */
        System.out.println("\nProducts grouped by description:");
        session.createQuery(
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
                Object[].class)
                .list()
                .forEach(r -> System.out.println(r[0] + " -> " + r[1]));

        /* ------------------------------------------------
           8. WHERE (PRICE RANGE)
        ------------------------------------------------ */
        System.out.println("\nProducts with price between 1000 and 20000:");
        session.createQuery(
                "FROM Product p WHERE p.price BETWEEN 1000 AND 20000",
                Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        /* ------------------------------------------------
           9. LIKE OPERATIONS
        ------------------------------------------------ */
        System.out.println("\nNames starting with 'M':");
        session.createQuery(
                "FROM Product p WHERE p.name LIKE 'M%'", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName()));

        System.out.println("\nNames ending with 'r':");
        session.createQuery(
                "FROM Product p WHERE p.name LIKE '%r'", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName()));

        System.out.println("\nNames containing 'top':");
        session.createQuery(
                "FROM Product p WHERE p.name LIKE '%top%'", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName()));

        System.out.println("\nNames with exact length 5:");
        session.createQuery(
                "FROM Product p WHERE LENGTH(p.name) = 5", Product.class)
                .list()
                .forEach(p -> System.out.println(p.getName()));

        session.close();
        factory.close();

        System.out.println("\nSKILL-3 COMPLETED SUCCESSFULLY");
    }
}



/*
package klu.hibernate_crud;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        System.out.println("Hibernate Product CRUD Application");

        // 1. Load Hibernate Configuration
        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(Product.class);

        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();

       
           //INSERT PRODUCTS
       
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);
        Product p3 = new Product("Keyboard", "Mechanical Keyboard", 3500, 25);
        Product p4 = new Product("Monitor", "LED Monitor", 15000, 12);

        session.save(p1);
        session.save(p2);
        session.save(p3);
        session.save(p4);

        tx.commit();

      /*
           2. RETRIEVE ALL PRODUCTS SORTED BY NAME
           a) Ascending
        
        System.out.println("\nProducts sorted by name (ASC):");

        String hqlAsc = "FROM Product p ORDER BY p.name ASC";
        List<Product> ascList =
                session.createQuery(hqlAsc, Product.class).list();

        for (Product p : ascList) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getPrice() + " " +
                    p.getQuantity()
            );
        }

        /* ---------------------------------------------------
           b) Descending
        --------------------------------------------------- */
      /*  System.out.println("\nProducts sorted by name (DESC):");

        String hqlDesc = "FROM Product p ORDER BY p.name DESC";
        List<Product> descList =
                session.createQuery(hqlDesc, Product.class).list();

        for (Product p : descList) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getPrice() + " " +
                    p.getQuantity()
            );
        }

        /* ---------------------------------------------------
           3. SORT PRODUCTS BY PRICE (HIGHEST FIRST)
        --------------------------------------------------- */
       /* System.out.println("\nProducts sorted by price (Highest First):");

        String hqlPrice = "FROM Product p ORDER BY p.price DESC";
        List<Product> priceList =
                session.createQuery(hqlPrice, Product.class).list();

        for (Product p : priceList) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getPrice()
            );
        }

        /* ---------------------------------------------------
           4. PAGINATION
           a) First 3 Products
        --------------------------------------------------- */
       /* System.out.println("\nFirst 3 Products:");

        Query<Product> query1 =
                session.createQuery("FROM Product", Product.class);
        query1.setFirstResult(0);
        query1.setMaxResults(3);

        List<Product> first3 = query1.list();

        for (Product p : first3) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getPrice()
            );
        }

        /* ---------------------------------------------------
           b) Next 3 Products
        --------------------------------------------------- */
      /*  System.out.println("\nNext 3 Products:");

        Query<Product> query2 =
                session.createQuery("FROM Product", Product.class);
        query2.setFirstResult(3);
        query2.setMaxResults(3);

        List<Product> next3 = query2.list();

        for (Product p : next3) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getPrice()
            );
        }

        session.close();
        factory.close();

        System.out.println("\nApplication Finished Successfully");
    }
}

*/














/*
package klu.hibernate_crud;

import java.util.List;
import java.util.ListIterator;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.query.*;

public class App {

    public static void main(String[] args) {

        System.out.println("Hello World!");

        Configuration config = new Configuration();
        config.configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // 3. HQL queries to retrieve all Employees sorted by first name

        // Ascending order
        String hqlascending = "FROM employee e ORDER BY e.fn ASC";
        List<employee> employeeasc =
                session.createQuery(hqlascending, employee.class).list();

        for (employee emp : employeeasc) {
            System.out.println(
                emp.getId() + " " +
                emp.getFn() + " " +
                emp.getLn() + " " +
                emp.getSal()
            );
        }

        System.out.println();

        // Descending order
        String hqldesc = "FROM employee e ORDER BY e.fn DESC";
        List<employee> employeedescending =
                session.createQuery(hqldesc, employee.class).list();

        for (employee emp : employeedescending) {
            System.out.println(
                emp.getId() + " " +
                emp.getFn() + " " +
                emp.getLn() + " " +
                emp.getSal()
            );
        }

        // 4. Sort employees by highest salary
        System.out.println("Printing highest salary employees");

        String hqlhighestsalary =
                "FROM employee e ORDER BY e.sal DESC";
        List<employee> employeehighsal =
                session.createQuery(hqlhighestsalary, employee.class).list();

        for (employee emp : employeehighsal) {
            System.out.println(
                emp.getId() + " " +
                emp.getFn() + " " +
                emp.getLn() + " " +
                emp.getSal()
            );
        }

        // 5. Pagination using HQL
        Query<employee> query1 =
                session.createQuery("FROM employee", employee.class);

        query1.setFirstResult(0);
        query1.setMaxResults(3);

        List<employee> first3emp = query1.list();

        for (employee emp : first3emp) {
            System.out.println(
                emp.getId() + " " +
                emp.getFn() + " " +
                emp.getLn() + " " +
                emp.getSal()
            );
        }

        // CRUD Operations (commented)

        // INSERT
        employee e = new employee();
        e.setFn("M");
        e.setLn("deepu");
        e.setSal(10.35);
        session.save(e);
        tx.commit();

        // RETRIEVE
        employee e1 = session.find(employee.class, 1);
        System.out.println("Retrieved successfully " + e1.getSal());

        // UPDATE
        Transaction tx1 = session.beginTransaction();
        employee e2 = session.find(employee.class, 2);
        e2.setSal(2000);
        tx1.commit();

        // DELETE
        Transaction tx2 = session.beginTransaction();
        employee e3 = session.find(employee.class, 3);
        session.delete(e3);
        tx2.commit();

        session.close();
        factory.close();
    }
}
*/
