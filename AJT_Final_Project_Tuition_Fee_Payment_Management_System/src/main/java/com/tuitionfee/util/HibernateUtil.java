package com.tuitionfee.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hibernate SessionFactory Singleton Manager.
 * Loads settings and entity mappings from hibernate.cfg.xml.
 */
public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Create the SessionFactory from hibernate.cfg.xml and allow env overrides
            Configuration configuration = new Configuration().configure("hibernate.cfg.xml");

            String envUrl = System.getenv("DB_URL");
            if (envUrl != null && !envUrl.trim().isEmpty()) {
                configuration.setProperty("hibernate.connection.url", envUrl.trim());
            }
            String envUser = System.getenv("DB_USERNAME");
            if (envUser != null && !envUser.trim().isEmpty()) {
                configuration.setProperty("hibernate.connection.username", envUser.trim());
            }
            String envPass = System.getenv("DB_PASSWORD");
            if (envPass != null && !envPass.trim().isEmpty()) {
                configuration.setProperty("hibernate.connection.password", envPass.trim());
            }

            return configuration.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("[HibernateUtil] Initial SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Returns the singleton SessionFactory instance.
     * @return SessionFactory
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Closes the SessionFactory on application shutdown.
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}
