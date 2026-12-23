package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.models.User;
import com.pluralsight.foodtruck.service.ReviewService;
import com.pluralsight.foodtruck.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin
public class ReviewController {
    private final ReviewService reviewService;
    private final UserService userService;

    public ReviewController(ReviewService reviewService, UserService userService) {
        this.reviewService = reviewService;
        this.userService = userService;
    }

    // GET /reviews
    @GetMapping
    public List<Review> getAll(@RequestParam(required = false) Integer truckId) {
        return reviewService.getAll(truckId);
    }

    // GET /reviews/3
    @GetMapping("/{id}")
    public Review getById(@PathVariable int id) {
        if (id < 1){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request with id " + id);
        }

        Review review = reviewService.getById(id);

        if (review == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        return review;
    }

    // POST /reviews
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Review> create(@RequestBody Review review, Principal principal) {
        checkRating(review);

        User user = userService.getByUserName(principal.getName());

        try {
            Review saved = reviewService.create(review, user.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }catch (IllegalArgumentException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    // PUT /reviews/3
    @PutMapping("/{id}")
    public Review update(@PathVariable int id, @RequestBody Review review) {
        checkRating(review);

        Review updated = reviewService.update(id, review);

        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        return updated;
    }

    // DELETE /reviews/3
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (reviewService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        reviewService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private void checkRating(Review review){
        if (review.getRating() > 5 || review.getRating() < 1){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rating must be between 1 and 5");
        }
    }
}
