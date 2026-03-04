package klh.com.hibdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	//Employee e=new Employee();
    	//e.setId(101);
    	//e.setName("Shruthi");
    	//e.setDept("CSE");
        Configuration con=new Configuration().configure().addAnnotatedClass(Employee.class);
        SessionFactory sf=con.buildSessionFactory();
        Session session=sf.openSession();
        Employee e=session.find(Employee.class,398);
        System.out.println(e);
        //Transaction t=session.beginTransaction();
        //session.persist(e);
        //t.commit();
        session.close();
    }
}
