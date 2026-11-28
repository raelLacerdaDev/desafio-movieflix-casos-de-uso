package com.devsuperior.movieflix.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.repositories.ReviewRepository;

@Service
public class ReviewService {

    private final ReviewRepository repository;
    private final MovieService movieService;
    private final AuthService authService;

    public ReviewService(ReviewRepository repository, MovieService movieService, AuthService authService) {
        this.repository = repository;
        this.movieService = movieService;
        this.authService = authService;
    }

    @Transactional(readOnly = true)
    public List<ReviewDTO> findByMovie(Long movieId) {
        movieService.findMovie(movieId);
        return repository.findAllByMovieIdOrderById(movieId).stream().map(ReviewDTO::new).toList();
    }

    @Transactional
    public ReviewDTO insert(ReviewDTO dto) {
        Movie movie = movieService.findMovie(dto.getMovieId());
        Review review = new Review(null, dto.getText(), movie, authService.authenticated());
        return new ReviewDTO(repository.save(review));
    }
}
