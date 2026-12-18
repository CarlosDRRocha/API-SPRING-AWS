package com.eventostec.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI eventosTecOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("EventosTec API")
                .version("v1")
                .description("Event management API: events with S3 image upload and discount coupons "
                        + "(Java 21, Spring Boot, PostgreSQL, Flyway).")
                .license(new License().name("MIT")));
    }
}
