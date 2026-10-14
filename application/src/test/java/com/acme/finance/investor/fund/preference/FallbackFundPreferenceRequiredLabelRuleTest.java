package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackFundPreferenceRequiredLabelRule rule = new FallbackFundPreferenceRequiredLabelRule("fallback fund preference needs a value");
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
