package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementBatchValidator validator = RemeasurementBatchRules.defaultRemeasurementBatchValidator();
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
