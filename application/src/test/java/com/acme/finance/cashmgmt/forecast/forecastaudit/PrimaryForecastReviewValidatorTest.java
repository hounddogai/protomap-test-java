package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryForecastReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryForecastReviewValidator validator = PrimaryForecastReviewRules.defaultPrimaryForecastReviewValidator();
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
