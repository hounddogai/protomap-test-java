package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        WeightedPoolBaselineLocaleLengthRule rule = new WeightedPoolBaselineLocaleLengthRule(3600);
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
