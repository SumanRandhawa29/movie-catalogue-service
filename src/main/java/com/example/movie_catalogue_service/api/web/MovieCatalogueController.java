package com.example.movie_catalogue_service.api.web;

import com.example.movie_catalogue_service.api.models.CatalogItem;
import com.example.movie_catalogue_service.api.models.Movie;
import com.example.movie_catalogue_service.api.models.Rating;
import com.example.movie_catalogue_service.api.models.UserRating;
import com.example.movie_catalogue_service.core.MovieInfoService;
import com.example.movie_catalogue_service.core.MovieRatingService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/catalog")
public class MovieCatalogueController {

    private final MovieRatingService movieRatingService;
    private final MovieInfoService movieInfoService;

    public MovieCatalogueController(MovieRatingService movieRatingService, MovieInfoService movieInfoService) {
        this.movieRatingService = movieRatingService;
        this.movieInfoService = movieInfoService;
    }

    @GetMapping("/{userId}")
    public List<CatalogItem> getCatalogue(@PathVariable  String userId){
        UserRating userRatings = movieRatingService.getUserRating(userId);
        return userRatings.userRatings().stream().map(movieInfoService::getCatalogItem).collect(Collectors.toList());
    }

}
