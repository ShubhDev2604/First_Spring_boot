package com.lifehive.MyFirstSpringApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyFirstSpringAppApplication {
	static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(MyFirstSpringAppApplication.class, args);
        Dev d1 = context.getBean(Dev.class);
        d1.build();
	}
}
