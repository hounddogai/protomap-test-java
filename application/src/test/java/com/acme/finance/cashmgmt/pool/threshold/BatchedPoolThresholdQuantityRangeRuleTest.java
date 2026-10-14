package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        BatchedPoolThresholdQuantityRangeRule rule = new BatchedPoolThresholdQuantityRangeRule(120, 3600);
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
