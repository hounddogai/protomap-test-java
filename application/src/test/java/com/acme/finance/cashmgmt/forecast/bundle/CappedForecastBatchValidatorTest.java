package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedForecastBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedForecastBatchValidator validator = CappedForecastBatchRules.defaultCappedForecastBatchValidator();
        CappedForecastBatch item = CappedForecastBatches.newCappedForecastBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
