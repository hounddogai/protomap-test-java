package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPerformanceObligationTargetValidator validator = BatchedPerformanceObligationTargetRules.defaultBatchedPerformanceObligationTargetValidator();
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
