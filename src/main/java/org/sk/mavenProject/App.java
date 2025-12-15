package org.sk.mavenProject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        
        
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        String hql = "From KodnestStudent WHERE id > 1";
        Query<KodnestStudent> query = session.createQuery(hql, KodnestStudent.class);
        
        List<KodnestStudent> studentList = query.getResultList();
        
        studentList.forEach(System.out::println);
        transaction.commit();
        session.close();
        factory.close();
    }
}
