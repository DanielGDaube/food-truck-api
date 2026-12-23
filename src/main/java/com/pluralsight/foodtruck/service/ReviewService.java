package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getAll(Integer truckId) {
        List<Review> reviews = reviewRepository.findAll();

        return reviews.stream()
                .filter(review -> truckId == null || review.getTruckId() == truckId)
                .collect(Collectors.toList());
    }

    public Review getById(int id) {
        return reviewRepository.findById(id).orElse(null);
    }

    public Review create(Review review, int userId) {
        // id 0 means "new": save inserts a row and MySQL gives the id
        review.setReviewId(0);
        review.setUserId(userId);
        return reviewRepository.save(review);
    }

    // Returns null when there is no review with this id
    public Review update(int id, Review review) {
        Review existing = reviewRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        // PUT replaces the review: copy every field from the request
        existing.setTruckId(review.getTruckId());
        existing.setRating(review.getRating());
        existing.setComment(review.getComment());
        return reviewRepository.save(existing);
    }

    public void delete(int id) {
        reviewRepository.deleteById(id);
    }
}
