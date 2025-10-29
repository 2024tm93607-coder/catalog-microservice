package com.example.demo_mtech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.demo_mtech"})
public class DemoMtechApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoMtechApplication.class, args);
    }
}