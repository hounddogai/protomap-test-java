package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolBatchCodeLengthRule rule = new PoolBatchCodeLengthRule(64);
        PoolBatch item = PoolBatches.newPoolBatch("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
