package com.example.leadforge;

import org.springframework.boot.SpringApplication;

public class TestLeadForgeApplication {

    public static void main(String[] args) {
        SpringApplication.from(LeadForgeApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
