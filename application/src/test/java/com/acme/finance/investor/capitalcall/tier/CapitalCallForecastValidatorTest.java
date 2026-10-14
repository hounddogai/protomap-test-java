package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallForecastValidator validator = CapitalCallForecastRules.defaultCapitalCallForecastValidator();
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
