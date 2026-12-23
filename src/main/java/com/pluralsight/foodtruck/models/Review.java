package com.pluralsight.foodtruck.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "reviews")
public class Review {

    // 5 private fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "review_id")
    private int reviewId;

    @NotNull(message = "A truck id is required")
    @Column(name = "truck_id")
    private int truckId;

    @NotNull(message = "A user id is required")
    @Column(name = "user_id")
    private int userId;

    @Column(name = "rating")
    private int rating;

    @Column(name = "comment")
    private String comment;

    // empty constructor
    public Review() {}

    // constructor with 5 parameters
    public Review(int reviewId, int truckId, int userId, int rating, String comment) {
        this.reviewId = reviewId;
        this.truckId = truckId;
        this.userId = userId;
        this.rating = rating;
        this.comment = comment;
    }

    // Getters/Setters
    public int getReviewId() {
        return reviewId;
    }

    public Review setReviewId(int reviewId) {
        this.reviewId = reviewId;
        return this;
    }

    public int getTruckId() {
        return truckId;
    }

    public Review setTruckId(int truckId) {
        this.truckId = truckId;
        return this;
    }

    public int getUserId() {
        return userId;
    }

    public Review setUserId(int userId) {
        this.userId = userId;
        return this;
    }

    public int getRating() {
        return rating;
    }

    public Review setRating(int rating) {
        this.rating = rating;
        return this;
    }

    public String getComment() {
        return comment;
    }

    public Review setComment(String comment) {
        this.comment = comment;
        return this;
    }
}
