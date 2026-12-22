package com.cloudblitz;

import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StatusController {

    private final JdbcTemplate jdbcTemplate;

    public StatusController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/status")
    public Map<String, Object> getStatus() {
        Integer visitors = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM visitors",
            Integer.class
        );

        return Map.of(
            "message", "Welcome to Cloudblitz!",
            "frontend", "Running",
            "backend", "Java Spring Boot Running",
            "database", "MySQL Connected",
            "visitors", visitors
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "application", "Cloudblitz");
    }
}
