package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPoolThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedPoolThresholdRequiredCodeRule rule = new BatchedPoolThresholdRequiredCodeRule("batched pool threshold needs a value");
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
