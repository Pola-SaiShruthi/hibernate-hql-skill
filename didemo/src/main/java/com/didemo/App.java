package com.didemo;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
      developer d=(developer) context.getBean("Dev");
      //laptop l=(laptop) context.getBean("lap");
      d.build();
      
      //System.out.println(d.age);
      //l.compile();
        //developer d=new developer();
        //d.build();
        //laptop l=new laptop();
        //l.compile();
    }
}


