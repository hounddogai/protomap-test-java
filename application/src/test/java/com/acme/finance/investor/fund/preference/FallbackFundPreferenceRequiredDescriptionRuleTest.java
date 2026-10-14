package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundPreferenceRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        FallbackFundPreferenceRequiredDescriptionRule rule = new FallbackFundPreferenceRequiredDescriptionRule("fallback fund preference needs a value");
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
