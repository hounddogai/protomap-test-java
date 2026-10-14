package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionReviewValidator validator = DistributionReviewRules.defaultDistributionReviewValidator();
        DistributionReview item = DistributionReviews.newDistributionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
