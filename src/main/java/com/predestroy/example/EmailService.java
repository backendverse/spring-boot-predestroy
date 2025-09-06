package com.predestroy.example;

import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailService {

    public EmailService() {
        log.info("Email Service Bean Created In IOC Container");
    }

    @PreDestroy
    public void cleanUp() {
        log.info("Performing Resource CleanUp >> PreDestroy");
    }
}
