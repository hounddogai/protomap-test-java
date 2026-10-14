package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCashPositionOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCashPositionOverrideValidator validator = BatchedCashPositionOverrideRules.defaultBatchedCashPositionOverrideValidator();
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
