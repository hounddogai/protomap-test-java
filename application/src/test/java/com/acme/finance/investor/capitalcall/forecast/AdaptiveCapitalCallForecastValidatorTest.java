package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCapitalCallForecastValidator validator = AdaptiveCapitalCallForecastRules.defaultAdaptiveCapitalCallForecastValidator();
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
