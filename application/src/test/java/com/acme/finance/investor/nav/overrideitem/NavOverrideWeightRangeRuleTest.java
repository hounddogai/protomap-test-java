package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavOverrideWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        NavOverrideWeightRangeRule rule = new NavOverrideWeightRangeRule(3.2, 1828.6);
        NavOverride item = NavOverrides.newNavOverride("x", "y");
        item.setWeight(1830.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
