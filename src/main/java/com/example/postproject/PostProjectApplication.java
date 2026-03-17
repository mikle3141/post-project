package com.example.postproject;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@SpringBootApplication
public class PostProjectApplication {

    private static final Logger log = LoggerFactory.getLogger(PostProjectApplication.class);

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

            try {
                restClient
                        .post()
                        .uri(auditProperties.getUrl())
                        .body(dto)
                        .retrieve()
                        .toBodilessEntity();

                log.info("AuditDTO успешно отправлен на URL {}", auditProperties.getUrl());
            } catch (RestClientException ex) {
                log.error("Не удалось отправить AuditDTO на URL {}: {}", auditProperties.getUrl(), ex.getMessage(), ex);
            }
        };
    }
}

