package com.acme.finance.regreport.validation.request;

public final class ValidationReviews {
    private ValidationReviews() {}

    /** Starts a validation review in status proposed. */
    public static ValidationReview newValidationReview(String code, String name) {
        return new ValidationReview(code, name, "", 0, "", "", ValidationReviewStatus.PROPOSED);
    }
}
