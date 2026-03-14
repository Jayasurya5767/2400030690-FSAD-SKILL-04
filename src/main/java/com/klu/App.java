package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Constructor Injection Bean
        Student s1 = (Student) context.getBean("studentConstructor");
        System.out.println("Constructor Injection:");
        System.out.println(s1);

        // Setter Injection Bean
        Student s2 = (Student) context.getBean("studentSetter");
        System.out.println("\nSetter Injection:");
        System.out.println(s2);
    }
}