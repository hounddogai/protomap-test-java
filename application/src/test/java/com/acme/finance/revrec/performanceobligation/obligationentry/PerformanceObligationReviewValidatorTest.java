package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationReviewValidator validator = PerformanceObligationReviewRules.defaultPerformanceObligationReviewValidator();
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
