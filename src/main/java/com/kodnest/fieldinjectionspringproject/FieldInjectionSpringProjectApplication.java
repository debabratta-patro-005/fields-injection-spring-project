package com.kodnest.fieldinjectionspringproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FieldInjectionSpringProjectApplication {

    public static void main(String[] args) {
      ApplicationContext ac = SpringApplication.run(FieldInjectionSpringProjectApplication.class, args);
      Employee emp =  ac.getBean(Employee.class);
      System.out.println(emp);
    }

}
