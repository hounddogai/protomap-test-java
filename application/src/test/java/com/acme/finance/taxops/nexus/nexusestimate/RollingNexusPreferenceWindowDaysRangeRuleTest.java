package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusPreferenceWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RollingNexusPreferenceWindowDaysRangeRule rule = new RollingNexusPreferenceWindowDaysRangeRule(80, 1000);
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
