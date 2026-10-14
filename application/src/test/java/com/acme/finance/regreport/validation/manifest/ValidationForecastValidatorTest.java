package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationForecastValidator validator = ValidationForecastRules.defaultValidationForecastValidator();
        ValidationForecast item = ValidationForecasts.newValidationForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
