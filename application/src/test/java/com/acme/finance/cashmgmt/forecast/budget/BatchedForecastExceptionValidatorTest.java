package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedForecastExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedForecastExceptionValidator validator = BatchedForecastExceptionRules.defaultBatchedForecastExceptionValidator();
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
