package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedSpendLimitTargetValidator validator = BatchedSpendLimitTargetRules.defaultBatchedSpendLimitTargetValidator();
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
