package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultNavPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultNavPreferenceLabelLengthRule rule = new DefaultNavPreferenceLabelLengthRule(86400);
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
