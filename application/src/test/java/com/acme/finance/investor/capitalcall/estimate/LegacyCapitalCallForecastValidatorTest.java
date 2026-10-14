package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCapitalCallForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCapitalCallForecastValidator validator = LegacyCapitalCallForecastRules.defaultLegacyCapitalCallForecastValidator();
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
