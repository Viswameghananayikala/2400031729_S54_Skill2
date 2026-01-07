package com.klu.store.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    // SessionFactory is created only once
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml") // loads config file
                    .buildSessionFactory();
        } catch (Exception e) {
            System.out.println("SessionFactory creation failed");
            throw new ExceptionInInitializerError(e);
        }
    }

    // This method gives SessionFactory to DAO classes
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
