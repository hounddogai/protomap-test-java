package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedPoolBaselineTitleLengthRule rule = new WeightedPoolBaselineTitleLengthRule(32);
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
