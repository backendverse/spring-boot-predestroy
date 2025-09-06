package com.predestroy.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class PredestroyApplication {

	public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(PredestroyApplication.class, args);
//        run
//                .close();
    }

}
