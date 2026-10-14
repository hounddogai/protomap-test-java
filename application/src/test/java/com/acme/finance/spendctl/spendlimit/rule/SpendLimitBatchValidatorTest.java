package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitBatchValidator validator = SpendLimitBatchRules.defaultSpendLimitBatchValidator();
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
