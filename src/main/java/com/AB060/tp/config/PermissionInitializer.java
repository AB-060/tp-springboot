package com.AB060.tp.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class PermissionInitializer implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) {
        // Initialisation des permissions au demarrage
        System.out.println("Application demarree avec succes");
    }
}
