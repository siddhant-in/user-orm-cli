package org.code.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory sessionFactory;

    static {
        try {
            if (sessionFactory == null) {
                sessionFactory = new Configuration()
                        .configure()
                        .buildSessionFactory();
            }
        } catch (Exception e) {
            throw new RuntimeException("Error initializing Hibernate Util", e);
        }
    }
}
