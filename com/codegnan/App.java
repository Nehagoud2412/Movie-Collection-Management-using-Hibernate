package com.codegnan;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

import com.codegnan.entity.Movie;

public class App {

    public static void main(String[] args) {

        StandardServiceRegistry registry = null;
        SessionFactory sessionFactory = null;

        try {
            registry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();

            Metadata metadata = new MetadataSources(registry)
                    .getMetadataBuilder()
                    .build();

            sessionFactory = metadata.getSessionFactoryBuilder().build();

            try (Session session = sessionFactory.openSession()) {

                Transaction tx = session.beginTransaction();

                Movie movie = new Movie(2, "Interstellar", "Sci-Fi", 9.2);
                session.persist(movie);

                tx.commit();

                System.out.println("Movie inserted successfully!");
                System.out.println(movie);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sessionFactory != null)
                sessionFactory.close();
            if (registry != null)
                StandardServiceRegistryBuilder.destroy(registry);
            //fetch by movieId
            /*Movie movie = session.get(Movie.class, 1);

            if (movie != null) {
                System.out.println(movie);
            } else {
                System.out.println("Movie Not Found");
            }*/
            //Delete movie
            /*Transaction tx = session.beginTransaction();

Movie movie = session.get(Movie.class, 1);

if (movie != null) {
    session.delete(movie);
    System.out.println("Movie deleted: " + movie);
} else {
    System.out.println("Movie not found");
}

tx.commit();*/


        }
    }
}
