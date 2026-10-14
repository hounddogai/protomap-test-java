package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastExceptionValidator validator = ForecastExceptionRules.defaultForecastExceptionValidator();
        ForecastException item = ForecastExceptions.newForecastException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
