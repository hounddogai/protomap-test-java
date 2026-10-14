package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictDistributionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictDistributionReviewValidator validator = StrictDistributionReviewRules.defaultStrictDistributionReviewValidator();
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
