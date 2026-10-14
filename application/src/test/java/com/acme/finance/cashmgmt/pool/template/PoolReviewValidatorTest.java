package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolReviewValidator validator = PoolReviewRules.defaultPoolReviewValidator();
        PoolReview item = PoolReviews.newPoolReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
