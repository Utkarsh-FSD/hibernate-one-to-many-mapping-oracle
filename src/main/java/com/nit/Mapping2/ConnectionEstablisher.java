package com.nit.Mapping2;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ConnectionEstablisher {

    private static SessionFactory factory;

    public static SessionFactory getConnection() {
        if (factory == null) {
            factory = new Configuration()
                .configure("hibernate-cnf.xml")
                .buildSessionFactory();
        }
        return factory;
    }
}
