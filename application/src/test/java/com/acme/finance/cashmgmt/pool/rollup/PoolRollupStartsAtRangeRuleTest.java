package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRollupStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PoolRollupStartsAtRangeRule rule = new PoolRollupStartsAtRangeRule(64, 255);
        PoolRollup item = PoolRollups.newPoolRollup("x", "y");
        item.setStartsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
