package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNavRuleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        FallbackNavRuleWindowDaysRangeRule rule = new FallbackNavRuleWindowDaysRangeRule(120, 86400);
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
