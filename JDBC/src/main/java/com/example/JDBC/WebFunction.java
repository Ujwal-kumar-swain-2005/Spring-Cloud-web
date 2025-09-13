package com.example.JDBC;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Configuration
public class WebFunction {

    @Bean
    public Supplier<String> sayHello() {
        return () -> "Hello how are you";
    }

    @Bean
    public Supplier<String> sayBye() {
        return () -> "Bye, see you soon";
    }

    @Bean
    public Function<String, String> greetUser() {
        return name -> "Hello " + name;
    }
    @Bean
    public Function<Map<String, Object>, String> processUser() {
        return userMap -> {
            String name = (String) userMap.get("name");
            Integer age = (Integer) userMap.get("age");
            return String.format("User: %s, Age: %d", name, age);
        };
    }
    @Bean
    public Function<List<String>, List<String>> processNames() {
        return names -> names.stream()
                .map(name -> "Hello " + name)
                .collect(Collectors.toList());
    }
    @Bean
    public Function<String, Map<String, Object>> analyzeText() {
        return text -> {
            Map<String, Object> result = new HashMap<>();
            result.put("length", text.length());
            result.put("wordCount", text.split("\\s+").length);
            result.put("upperCase", text.toUpperCase());
            return result;
        };
    }
    @Bean
    public Function<UserRequest, UserResponse> validateAndProcess() {
        return request -> {
            UserResponse response = new UserResponse();

            if (request.getName() == null || request.getName().isEmpty()) {
                response.setError("Name is required");
                return response;
            }

            response.setMessage("Hello " + request.getName());
            response.setTimestamp(LocalDateTime.now());
            return response;
        };
    }
    @Bean
    public Function<String, String> processAndGreet() {
        return input -> {
            String processed = input.trim().toLowerCase();
            return "Hello " + processed + "!";
        };
    }
    @Bean
    public Function<String, Mono<String>> asyncGreet() {
        return name -> Mono.just("Async Hello " + name)
                .delayElement(Duration.ofMillis(500));
    }

    @Bean
    public Function<String, String> safeGreet() {
        return name -> {
            try {
                if (name == null || name.isEmpty()) {
                    return "Hello Anonymous";
                }
                return "Hello " + name;
            } catch (Exception e) {
                return "Error: " + e.getMessage();
            }
        };
    }
}

