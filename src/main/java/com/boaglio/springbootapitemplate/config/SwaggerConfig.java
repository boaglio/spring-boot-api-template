package com.boaglio.springbootapitemplate.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * Swagger Config - OpenAPI v3
 * 
 * @author Fernando Boaglio
 *
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI api() {
        return new OpenAPI().info(new Info().title("Spring Boot API Template").version("v1.0"));
    }
}
