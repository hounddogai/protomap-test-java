package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CovenantPreferenceLabelLengthRule rule = new CovenantPreferenceLabelLengthRule(120);
        CovenantPreference item = CovenantPreferences.newCovenantPreference("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
