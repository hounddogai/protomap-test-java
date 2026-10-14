package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedPeriodCloseBundleLabelLengthRule rule = new BatchedPeriodCloseBundleLabelLengthRule(64);
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
