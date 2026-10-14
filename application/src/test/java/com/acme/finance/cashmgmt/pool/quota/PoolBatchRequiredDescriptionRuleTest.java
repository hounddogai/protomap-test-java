package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBatchRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PoolBatchRequiredDescriptionRule rule = new PoolBatchRequiredDescriptionRule("pool batch needs an entry");
        PoolBatch item = PoolBatches.newPoolBatch("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
