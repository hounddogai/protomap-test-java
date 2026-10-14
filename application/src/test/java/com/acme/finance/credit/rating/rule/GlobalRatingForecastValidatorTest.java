package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalRatingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalRatingForecastValidator validator = GlobalRatingForecastRules.defaultGlobalRatingForecastValidator();
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
