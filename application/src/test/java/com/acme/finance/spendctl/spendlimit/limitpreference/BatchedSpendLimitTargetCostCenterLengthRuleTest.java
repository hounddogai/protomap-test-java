package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        BatchedSpendLimitTargetCostCenterLengthRule rule = new BatchedSpendLimitTargetCostCenterLengthRule(255);
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
