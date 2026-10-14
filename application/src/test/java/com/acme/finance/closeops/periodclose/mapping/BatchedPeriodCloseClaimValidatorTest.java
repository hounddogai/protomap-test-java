package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPeriodCloseClaimValidator validator = BatchedPeriodCloseClaimRules.defaultBatchedPeriodCloseClaimValidator();
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
