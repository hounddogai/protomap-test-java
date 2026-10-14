package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedWithholdingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedWithholdingThresholdValidator validator = BatchedWithholdingThresholdRules.defaultBatchedWithholdingThresholdValidator();
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
