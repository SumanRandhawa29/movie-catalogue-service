package com.example.movie_catalogue_service.core;


import com.example.movie_catalogue_service.api.models.CatalogItem;
import com.example.movie_catalogue_service.api.models.Movie;
import com.example.movie_catalogue_service.api.models.Rating;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MovieInfoService {

    private final RestTemplate restTemplate;

    public MovieInfoService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "movieCatalogueItem", fallbackMethod = "getCatalogItemFallback")
    public CatalogItem getCatalogItem(Rating rating) {
        Movie movie = restTemplate.getForObject("http://movie-info/movieInfo/external/"+ rating.movieId(), Movie.class);
        return new CatalogItem(movie.name(), movie.description(), rating.rating());
    }

    public CatalogItem getCatalogItemFallback(Rating rating, Throwable throwable) {
        return new CatalogItem("No Movie", "No Description", rating.rating());
    }


}
