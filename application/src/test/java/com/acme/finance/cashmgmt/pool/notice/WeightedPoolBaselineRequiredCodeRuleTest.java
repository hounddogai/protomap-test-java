package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedPoolBaselineRequiredCodeRule rule = new WeightedPoolBaselineRequiredCodeRule("weighted pool baseline needs this field");
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
