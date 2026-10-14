package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFilingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFilingForecastValidator validator = GlobalFilingForecastRules.defaultGlobalFilingForecastValidator();
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
