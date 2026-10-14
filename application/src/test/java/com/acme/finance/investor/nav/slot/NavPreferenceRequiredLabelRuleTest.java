package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        NavPreferenceRequiredLabelRule rule = new NavPreferenceRequiredLabelRule("nav preference needs this field");
        NavPreference item = NavPreferences.newNavPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
