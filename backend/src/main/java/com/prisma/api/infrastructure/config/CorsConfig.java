package com.prisma.api.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * RESPONSABLE: Keila
 * MÓDULO: Configuración de Red — CORS (Cross-Origin Resource Sharing)
 *
 * Permite que la aplicación React (Vite) corriendo en http://localhost:5173
 * realice peticiones HTTP a los endpoints de esta API Spring Boot (puerto 8080).
 */
@Configuration
public class CorsConfig {

    // CORS_ALLOWED_ORIGINS admite una lista separada por comas para los despliegues
    @Bean
    public WebMvcConfigurer corsConfigurer(
            @Value("${CORS_ALLOWED_ORIGINS:http://localhost:5173,http://127.0.0.1:5173,http://localhost:3000}")
            String[] allowedOrigins
    ) {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins(allowedOrigins)
                        .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true)
                        .maxAge(3600);
            }
        };
    }
}
