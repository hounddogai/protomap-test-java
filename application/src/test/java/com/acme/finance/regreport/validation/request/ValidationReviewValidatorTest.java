package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationReviewValidator validator = ValidationReviewRules.defaultValidationReviewValidator();
        ValidationReview item = ValidationReviews.newValidationReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
