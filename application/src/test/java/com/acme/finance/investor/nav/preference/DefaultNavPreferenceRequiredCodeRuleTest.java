package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNavPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultNavPreferenceRequiredCodeRule rule = new DefaultNavPreferenceRequiredCodeRule("default nav preference needs this field");
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
