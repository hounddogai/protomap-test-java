package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        BatchedPoolThresholdOwnerIdLengthRule rule = new BatchedPoolThresholdOwnerIdLengthRule(64);
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("x", "y");
        item.setOwnerId("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
