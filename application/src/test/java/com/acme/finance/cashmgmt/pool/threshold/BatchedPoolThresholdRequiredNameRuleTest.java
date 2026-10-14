package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedPoolThresholdRequiredNameRule rule = new BatchedPoolThresholdRequiredNameRule("batched pool threshold needs an entry");
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
