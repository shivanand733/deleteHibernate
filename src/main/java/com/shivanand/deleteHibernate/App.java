package com.shivanand.deleteHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class App {
    public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
//    	System.out.println("Enter Employee Name, Salary and Department");
//       Employee e1 = new Employee(scan.next(), scan.nextInt(), scan.next());
//       System.out.println(e1);
//       
       //hiberanate connections \
       System.err.println("Step 1,2");
       
//       Configuration configuration = new Configuration()
//    		   .configure("hibernate.cfg.xml");
       Configuration configuration = new Configuration();
       configuration.configure("hibernate.cfg.xml");
       
       SessionFactory factory = configuration.buildSessionFactory();
       System.err.println("Step 3");
       Session session = factory.openSession();
       
       System.err.println("Step 4");
       Transaction transaction = session.beginTransaction();
       
       System.err.println("Step 5");
       System.out.println("Enter id to delete the details");
       Employee reff = session.get(Employee.class, scan.nextInt());
       
       if (reff != null) {
    	   session.remove(reff);
		   System.out.println("Deleted: " + reff);
    	    
       }
       else {
    	   System.out.println("there is no data with this id");
       }
       System.err.println("Step 6");
       transaction.commit();
       System.err.println("Step 7");
       session.close();
       factory.close();
    }
}
