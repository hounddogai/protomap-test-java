package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBatchDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PoolBatchDescriptionLengthRule rule = new PoolBatchDescriptionLengthRule(80);
        PoolBatch item = PoolBatches.newPoolBatch("x", "y");
        item.setDescription("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
