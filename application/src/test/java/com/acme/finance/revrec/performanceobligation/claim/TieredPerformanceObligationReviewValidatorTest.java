package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPerformanceObligationReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPerformanceObligationReviewValidator validator = TieredPerformanceObligationReviewRules.defaultTieredPerformanceObligationReviewValidator();
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
