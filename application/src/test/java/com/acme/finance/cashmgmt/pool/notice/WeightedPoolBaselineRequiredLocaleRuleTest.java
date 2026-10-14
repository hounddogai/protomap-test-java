package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        WeightedPoolBaselineRequiredLocaleRule rule = new WeightedPoolBaselineRequiredLocaleRule("weighted pool baseline needs an entry");
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
