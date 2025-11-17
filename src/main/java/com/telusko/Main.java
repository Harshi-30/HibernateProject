package com.telusko;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.setLid(105);
        l1.setBrand("Asus");
        l1.setModel("Air");
        l1.setRam(16);
//        Laptop l2 = new Laptop();
//        l2.setLid(102);
//        l2.setBrand("dell");
//        l2.setModel("Xps");
//        l2.setRam(32);
//
//        Laptop l3 = new Laptop();
//        l3.setLid(103);
//        l3.setBrand("Apple");
//        l3.setModel("MacBook Air");
//        l3.setRam(8);
//
//        Alian a1 = new Alian();
//        a1.setaId(1);
//        a1.setaName("Harshi");
//        a1.setTec("Java");
//        a1.setLaptops(Arrays.asList(l2));
//
//        Alian a2 = new Alian();
//        a2.setaId(2);
//        a2.setaName("Shita");
//        a2.setTec("React");
//        a2.setLaptops(Arrays.asList(l1));
//
//



//    Student s1 = new Student();
//  Student s2 = new Student();
//
//        s1.setRollNo(110);
//        s1.setsAge(22);
//        s1.setsName("Yash");
//        System.out.println(s1);

        Configuration cfg = new Configuration();
//        cfg.addAnnotatedClass(com.telusko.Alian.class);
        cfg.addAnnotatedClass(com.telusko.Laptop.class);
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        String brand = "Asus";
        Query query = session.createQuery(" select brand, model from Laptop where brand like ?1");
        query.setParameter(1,brand);
                List<Object[]> laptops =query.getResultList();
                for(Object[] data : laptops){
                    System.out.println((String) data[0]+" "+ (String) data[1]);
                }
                System.out.println(laptops);
//        s1 = session.find(Student.class ,111);
//        Transaction transaction = session.beginTransaction();
//                session.persist(l1);
//        transaction.commit();
//
//        Alian a5 = session.find(Alian.class,2);
////        System.out.println(a1);

        session.close();
        sf.close();
    }
}