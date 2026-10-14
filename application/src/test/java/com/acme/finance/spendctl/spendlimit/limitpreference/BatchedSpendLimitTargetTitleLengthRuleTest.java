package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BatchedSpendLimitTargetTitleLengthRule rule = new BatchedSpendLimitTargetTitleLengthRule(1000);
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
