package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedPoolThresholdNameLengthRule rule = new BatchedPoolThresholdNameLengthRule(64);
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
