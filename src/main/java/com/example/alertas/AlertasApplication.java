package com.example.alertas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AlertasApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlertasApplication.class, args);
    }

}
