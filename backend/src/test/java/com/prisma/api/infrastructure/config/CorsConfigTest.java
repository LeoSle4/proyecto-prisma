package com.prisma.api.infrastructure.config;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CorsConfigTest {

    private static class InspectableRegistry extends CorsRegistry {
        Map<String, CorsConfiguration> configurations() {
            return getCorsConfigurations();
        }
    }

    private List<String> allowedOrigins(String[] origins) {
        InspectableRegistry registry = new InspectableRegistry();
        new CorsConfig().corsConfigurer(origins).addCorsMappings(registry);
        return registry.configurations().get("/api/**").getAllowedOrigins();
    }

    @Test
    @DisplayName("Allows exactly the configured origins")
    void usesConfiguredOrigins() {
        assertEquals(
                List.of("https://erp.example.com", "https://store.example.com"),
                allowedOrigins(new String[] {"https://erp.example.com", "https://store.example.com"})
        );
    }
}
