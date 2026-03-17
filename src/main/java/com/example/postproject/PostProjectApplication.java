package com.example.postproject;

import java.time.Instant;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class PostProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(PostProjectApplication.class, args);
    }

    @Bean
    RestClient restClient() {
        return RestClient.create();
    }

    @Bean
    CommandLineRunner sendAuditOnStartup(
            RestClient restClient,
            AuditProperties auditProperties
    ) {
        return args -> {
            AuditDTO dto = new AuditDTO(
                    "example-id",
                    Instant.now(),
                    "Audit event from PostProjectApplication"
            );

            restClient
                    .post()
                    .uri(auditProperties.getUrl())
                    .body(dto)
                    .retrieve()
                    .toBodilessEntity();
        };
    }
}

