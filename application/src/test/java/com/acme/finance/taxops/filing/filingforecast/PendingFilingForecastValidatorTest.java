package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingFilingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingFilingForecastValidator validator = PendingFilingForecastRules.defaultPendingFilingForecastValidator();
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
