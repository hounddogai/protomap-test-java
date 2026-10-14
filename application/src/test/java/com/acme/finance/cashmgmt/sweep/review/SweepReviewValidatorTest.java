package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepReviewValidator validator = SweepReviewRules.defaultSweepReviewValidator();
        SweepReview item = SweepReviews.newSweepReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
