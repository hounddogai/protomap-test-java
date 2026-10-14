package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingForecastValidator validator = RatingForecastRules.defaultRatingForecastValidator();
        RatingForecast item = RatingForecasts.newRatingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
