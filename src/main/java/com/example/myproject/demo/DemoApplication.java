package com.example.myproject.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		testMethod();
		SpringApplication.run(DemoApplication.class, args);
	}
	public static void testMethod() {
		System.out.println("\n\n\n\n<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<This is a test method.\n\n\n\n");
	}

}
