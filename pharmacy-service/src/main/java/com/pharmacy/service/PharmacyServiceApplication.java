package com.pharmacy.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class PharmacyServiceApplication {

    private static final Logger log = LoggerFactory.getLogger(PharmacyServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(PharmacyServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner printBranchInfo(
            @Value("${app.branch-name}") String branchName,
            @Value("${app.hotline}") String hotline) {
        return args -> {
            log.info("=========================================================");
            log.info(" PHARMACY-SERVICE DA KHOI DONG THANH CONG");
            log.info(" Ten chi nhanh : {}", branchName);
            log.info(" Hotline       : {}", hotline);
            log.info("=========================================================");
        };
    }
}
