package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseBundleMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        BatchedPeriodCloseBundleMaximumRangeRule rule = new BatchedPeriodCloseBundleMaximumRangeRule(1.1, 4885.2);
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("x", "y");
        item.setMaximum(4886.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
