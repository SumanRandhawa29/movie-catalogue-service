package com.example.movie_catalogue_service.core;

import com.example.movie_catalogue_service.api.models.Rating;
import com.example.movie_catalogue_service.api.models.UserRating;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class MovieRatingService {

    //this is in reactive programming space of spring boot ecosystem, learn about it later
    private final WebClient.Builder webClientBuilder;

    public MovieRatingService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @CircuitBreaker(name = "userRating", fallbackMethod = "getUserRatingFallbackMethod")
    public UserRating getUserRating(String userId) {
        return webClientBuilder.build()
                .get()
                .uri("http://movie-rating/user/" + userId)
                .retrieve()
                .bodyToMono(UserRating.class)
                .block();

    }

    public UserRating getUserRatingFallbackMethod(String userId, Throwable throwable) {
        return new UserRating(List.of(new Rating(0,0)));
    }
}
