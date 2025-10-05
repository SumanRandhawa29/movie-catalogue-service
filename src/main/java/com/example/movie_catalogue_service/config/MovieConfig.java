package com.example.movie_catalogue_service.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class MovieConfig {

    @LoadBalanced
    @Bean
    public RestTemplate getRestTemplate(){;
        return new RestTemplate();
    }

    @LoadBalanced
    @Bean
    public WebClient.Builder getWebClientBuilder(){
        return WebClient.builder();
    }
}
//@LoadBalanced is used to make the RestTemplate or WebClient load balanced, so that it can use the service registry to find the instances of the services.
