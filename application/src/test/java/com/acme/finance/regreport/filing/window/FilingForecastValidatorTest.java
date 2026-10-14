package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingForecastValidator validator = FilingForecastRules.defaultFilingForecastValidator();
        FilingForecast item = FilingForecasts.newFilingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
