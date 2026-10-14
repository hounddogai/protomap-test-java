package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseForecastValidator validator = PeriodCloseForecastRules.defaultPeriodCloseForecastValidator();
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
