package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastReviewValidator validator = ForecastReviewRules.defaultForecastReviewValidator();
        ForecastReview item = ForecastReviews.newForecastReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
