package com.example.google_auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.stereotype.Component;

import java.util.Collection;


@SpringBootApplication
public class GoogleAuthApplication {

//    @Value("${clientId}")
//    private String clientId;
//
//    @Value("${clientSecret}")
//    private String clientSecret;


	public static void main(String[] args) {
		SpringApplication.run(GoogleAuthApplication.class, args);
	}

//    @EventListener(ApplicationReadyEvent.class)
    @EventListener(ContextRefreshedEvent.class) // triggered after bean creation, but before the server starts
    public void afterStartUp(ContextRefreshedEvent event) {
        System.out.println("App started!");

//        ConfigurableEnvironment env = (ConfigurableEnvironment) event.getApplicationContext().getEnvironment();
//
//        env.getPropertySources()
//                .stream()
//                .filter(ps -> ps instanceof MapPropertySource)
//                .map(ps -> ((MapPropertySource) ps).getSource().keySet())
//                .flatMap(Collection::stream)
//                .distinct()
//                .sorted()
//                .forEach(key -> System.out.println("{}={}" + key + env.getProperty(key)));
//        System.out.println("clientId " + clientId);
//        System.out.println("clientSecret " + clientSecret);
    }

}
