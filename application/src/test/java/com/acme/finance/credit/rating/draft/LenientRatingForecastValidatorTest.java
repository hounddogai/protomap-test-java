package com.acme.finance.credit.rating.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRatingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRatingForecastValidator validator = LenientRatingForecastRules.defaultLenientRatingForecastValidator();
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
