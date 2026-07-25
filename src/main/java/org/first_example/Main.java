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

        alien alien = new alien();
        alien.setId(1);
        alien.setName("alien");
        alien.setTech("Java");
        alien.setLaptops(Arrays.asList(l1,l2));


        l1.setAlien1(alien);
        l2.setAlien1(alien);


        SessionFactory sf = new Configuration()
                .addAnnotatedClass(org.first_example.alien.class)
                .addAnnotatedClass(org.first_example.Laptop.class)
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session =sf.openSession();

        Transaction tx = session.beginTransaction();


        session.persist(l1);
        session.persist(l2);
        session.persist(alien);

        tx.commit();

        //alien alien1 =session.get(alien.class,1);



        session.close();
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

