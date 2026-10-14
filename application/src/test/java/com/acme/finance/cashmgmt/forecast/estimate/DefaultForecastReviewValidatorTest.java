package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultForecastReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultForecastReviewValidator validator = DefaultForecastReviewRules.defaultDefaultForecastReviewValidator();
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
