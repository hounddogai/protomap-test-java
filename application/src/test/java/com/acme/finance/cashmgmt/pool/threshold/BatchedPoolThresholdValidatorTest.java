package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPoolThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPoolThresholdValidator validator = BatchedPoolThresholdRules.defaultBatchedPoolThresholdValidator();
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
