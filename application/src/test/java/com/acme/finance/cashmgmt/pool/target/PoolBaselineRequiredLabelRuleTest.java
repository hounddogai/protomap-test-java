package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PoolBaselineRequiredLabelRule rule = new PoolBaselineRequiredLabelRule("pool baseline needs a value");
        PoolBaseline item = PoolBaselines.newPoolBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
