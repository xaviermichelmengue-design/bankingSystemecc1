package com.banking.configserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class M1ConfigServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(M1ConfigServiceApplication.class, args);
    }
}
