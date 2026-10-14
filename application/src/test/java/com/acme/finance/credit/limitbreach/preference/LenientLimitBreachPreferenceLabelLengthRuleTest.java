package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientLimitBreachPreferenceLabelLengthRule rule = new LenientLimitBreachPreferenceLabelLengthRule(86400);
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
