package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRollupCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PoolRollupCeilingRangeRule rule = new PoolRollupCeilingRangeRule(5.1, 391.5);
        PoolRollup item = PoolRollups.newPoolRollup("x", "y");
        item.setCeiling(393.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
