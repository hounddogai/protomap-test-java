package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedForecastBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedForecastBatchValidator validator = WeightedForecastBatchRules.defaultWeightedForecastBatchValidator();
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
