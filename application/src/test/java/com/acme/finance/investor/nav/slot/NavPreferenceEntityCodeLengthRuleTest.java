package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavPreferenceEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        NavPreferenceEntityCodeLengthRule rule = new NavPreferenceEntityCodeLengthRule(255);
        NavPreference item = NavPreferences.newNavPreference("x", "y");
        item.setEntityCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
