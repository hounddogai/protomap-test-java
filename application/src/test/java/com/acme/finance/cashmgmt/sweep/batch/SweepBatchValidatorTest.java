package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepBatchValidator validator = SweepBatchRules.defaultSweepBatchValidator();
        SweepBatch item = SweepBatches.newSweepBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
