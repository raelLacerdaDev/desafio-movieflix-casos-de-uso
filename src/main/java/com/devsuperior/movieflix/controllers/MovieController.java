package com.devsuperior.movieflix.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.services.MovieService;
import com.devsuperior.movieflix.services.ReviewService;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;
    private final ReviewService reviewService;

    public MovieController(MovieService movieService, ReviewService reviewService) {
        this.movieService = movieService;
        this.reviewService = reviewService;
    }

    @GetMapping
    public Page<MovieCardDTO> findByGenre(@RequestParam(defaultValue = "0") Long genreId, Pageable pageable) {
        return movieService.findByGenre(genreId, pageable);
    }

    @GetMapping("/{id}")
    public MovieDetailsDTO findById(@PathVariable Long id) {
        return movieService.findById(id);
    }

    @GetMapping("/{id}/reviews")
    public List<ReviewDTO> findReviews(@PathVariable Long id) {
        return reviewService.findByMovie(id);
    }
}
