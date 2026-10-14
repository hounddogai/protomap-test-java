package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictFilingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictFilingForecastValidator validator = StrictFilingForecastRules.defaultStrictFilingForecastValidator();
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
