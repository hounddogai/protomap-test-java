package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolThresholdTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PoolThresholdTitleLengthRule rule = new PoolThresholdTitleLengthRule(3600);
        PoolThreshold item = PoolThresholds.newPoolThreshold("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
