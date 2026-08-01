package org.first_example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.lang.reflect.Array;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Laptop l1 = new Laptop();
        l1.setLid(101);
        l1.setBrand("Dell");
        l1.setModel("XPS");
        l1.setRam(32);

        Laptop l2 = new Laptop();
        l2.setLid(102);
        l2.setBrand("Asus");
        l2.setModel("Rog");
        l2.setRam(16);

        Laptop l3 = new Laptop();
        l3.setLid(103);
        l3.setBrand("Apple");
        l3.setModel("Macbook");
        l3.setRam(8);

        alien alien = new alien();
        alien.setId(1);
        alien.setName("alien");
        alien.setTech("Ai");

        alien alien1 = new alien();
        alien1.setId(2);
        alien1.setName("sam");
        alien1.setTech("Java");

        alien alien2 = new alien();
        alien2.setId(3);
        alien2.setName("subhra");
        alien2.setTech("python");

        alien.setLaptops(Arrays.asList(l1,l2));
        alien1.setLaptops(Arrays.asList(l3));
/*
        l1.setAliens(Arrays.asList(alien,alien2));
        l2.setAliens(Arrays.asList(alien,alien1));
        l3.setAliens(Arrays.asList(alien1));*/



        SessionFactory sf = new Configuration()
                .addAnnotatedClass(org.first_example.alien.class)
                .addAnnotatedClass(org.first_example.Laptop.class)
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session =sf.openSession();

        Transaction tx = session.beginTransaction();


        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(alien);
        session.persist(alien1);
      //  session.persist(alien2);

        tx.commit();





        session.close();
        Session s = sf.openSession();
        alien alien5 =s.get(alien.class,1);
/*
         System.out.println(alien2);
*/
       s.close();
        sf.close();


        /*  Student s1 = new Student();
            *//*s1.setName("amit");
            s1.setAge(27);
            s1.setRollno(109);*//*
            //Student s1 = null;

        SessionFactory sf = new Configuration()
                                .addAnnotatedClass(org.first_example.Student.class)
                                .configure("hibernate.cfg.xml")
                                .buildSessionFactory();


        Session session =sf.openSession();


      // s2= session.load(Student.class, 102);


        Transaction tx = session.beginTransaction();
        //session.merge(s1);
        s1 = session.get(Student.class, 109);
        session.remove(s1);
       // session.persist(s);
        tx.commit();
        session.close();
        sf.close();
        System.out.println(s1);*/
        }
    }

