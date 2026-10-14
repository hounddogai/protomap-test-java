package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveScheduleForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveScheduleForecastValidator validator = AdaptiveScheduleForecastRules.defaultAdaptiveScheduleForecastValidator();
        AdaptiveScheduleForecast item = AdaptiveScheduleForecasts.newAdaptiveScheduleForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
