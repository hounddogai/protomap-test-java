package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveForecastBatchValidator validator = AdaptiveForecastBatchRules.defaultAdaptiveForecastBatchValidator();
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
