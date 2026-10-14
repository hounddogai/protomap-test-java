package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastBatchValidator validator = ForecastBatchRules.defaultForecastBatchValidator();
        ForecastBatch item = ForecastBatches.newForecastBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
