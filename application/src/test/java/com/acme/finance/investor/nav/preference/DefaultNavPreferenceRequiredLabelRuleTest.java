package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNavPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DefaultNavPreferenceRequiredLabelRule rule = new DefaultNavPreferenceRequiredLabelRule("default nav preference needs this field");
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
