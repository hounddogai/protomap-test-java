package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        BatchedPoolThresholdAmountRangeRule rule = new BatchedPoolThresholdAmountRangeRule(7.2, 4460.3);
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("x", "y");
        item.setAmount(4461.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
