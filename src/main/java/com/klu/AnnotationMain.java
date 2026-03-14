package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationMain {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(StudentConfig.class);

        Student student = context.getBean(Student.class);

        System.out.println("Annotation Configuration:");
        System.out.println(student);
    }
}