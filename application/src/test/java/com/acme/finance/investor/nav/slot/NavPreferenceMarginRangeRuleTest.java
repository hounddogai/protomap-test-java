package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavPreferenceMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        NavPreferenceMarginRangeRule rule = new NavPreferenceMarginRangeRule(1.0, 1513.9);
        NavPreference item = NavPreferences.newNavPreference("x", "y");
        item.setMargin(1515.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
