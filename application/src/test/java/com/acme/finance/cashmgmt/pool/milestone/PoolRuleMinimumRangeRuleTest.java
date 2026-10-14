package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolRuleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PoolRuleMinimumRangeRule rule = new PoolRuleMinimumRangeRule(4.6, 2714.4);
        PoolRule item = PoolRules.newPoolRule("x", "y");
        item.setMinimum(2715.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
