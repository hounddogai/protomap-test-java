package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolBatchVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PoolBatchVersionRangeRule rule = new PoolBatchVersionRangeRule(64, 255);
        PoolBatch item = PoolBatches.newPoolBatch("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
