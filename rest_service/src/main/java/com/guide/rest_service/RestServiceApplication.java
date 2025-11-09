package com.guide.rest_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication = THREE annotations in ONE:
 * 1. @Configuration: "I contain bean definitions"
 * 2. @EnableAutoConfiguration: "Auto-setup based on classpath"
 *    - Sees spring-web → auto-starts Tomcat on port 8080
 *    - Sees Jackson → auto-converts objects to JSON
 * 3. @ComponentScan: "Look for @Components in this package"
 *    - Discovers @RestController, @Service, etc.
 *
 * NO XML CONFIG NEEDED! Pure Java configuration.
 */
@SpringBootApplication
public class RestServiceApplication {

    /**
     * Main method - App entry point
     * SpringApplication.run() does ALL the magic:
     * 1. Starts embedded Tomcat server 
     * 2. Discovers GreetingController via @ComponentScan
     * 3. Auto_configures JSON conversion via Jackson
     * 4. Maps URLs to controller methods
     * 5. Your app is ready on http://localhost:8080!
     */
    public static void main(String[] args) {
        SpringApplication.run(RestServiceApplication.class, args);
    }
}