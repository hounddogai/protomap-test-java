package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNexusPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingNexusPreferenceLabelLengthRule rule = new RollingNexusPreferenceLabelLengthRule(255);
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
