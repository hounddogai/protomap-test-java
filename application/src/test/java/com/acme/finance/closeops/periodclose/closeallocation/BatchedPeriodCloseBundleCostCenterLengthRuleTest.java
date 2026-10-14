package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseBundleCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        BatchedPeriodCloseBundleCostCenterLengthRule rule = new BatchedPeriodCloseBundleCostCenterLengthRule(255);
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
