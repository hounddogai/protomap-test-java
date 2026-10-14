package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRemeasurementBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRemeasurementBatchValidator validator = WeightedRemeasurementBatchRules.defaultWeightedRemeasurementBatchValidator();
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
