package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNavPreferenceValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        DefaultNavPreferenceValueDateRangeRule rule = new DefaultNavPreferenceValueDateRangeRule(16, 86400);
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
