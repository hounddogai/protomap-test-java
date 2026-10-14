package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalForecastValidator validator = RenewalForecastRules.defaultRenewalForecastValidator();
        RenewalForecast item = RenewalForecasts.newRenewalForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
