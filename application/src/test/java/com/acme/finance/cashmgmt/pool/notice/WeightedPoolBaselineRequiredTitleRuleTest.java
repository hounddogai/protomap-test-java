package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedPoolBaselineRequiredTitleRule rule = new WeightedPoolBaselineRequiredTitleRule("weighted pool baseline needs this field");
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
