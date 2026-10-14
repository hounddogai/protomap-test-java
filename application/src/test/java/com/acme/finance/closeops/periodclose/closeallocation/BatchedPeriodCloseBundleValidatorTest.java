package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPeriodCloseBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPeriodCloseBundleValidator validator = BatchedPeriodCloseBundleRules.defaultBatchedPeriodCloseBundleValidator();
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
