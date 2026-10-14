package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBaselineLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PoolBaselineLabelLengthRule rule = new PoolBaselineLabelLengthRule(80);
        PoolBaseline item = PoolBaselines.newPoolBaseline("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
