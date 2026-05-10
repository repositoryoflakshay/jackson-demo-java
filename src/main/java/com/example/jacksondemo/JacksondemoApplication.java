package com.example.jacksondemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JacksondemoApplication {

    public static void main(String[] args) {

        SpringApplication.run(JacksondemoApplication.class, args);
        System.out.println("\nSystem booted!!\nEverything's up and good\nYou can start by going to 'localhost:8080' it may not show anything at first, so you have to call the endpoints that you have created!!\n");
    }

}
