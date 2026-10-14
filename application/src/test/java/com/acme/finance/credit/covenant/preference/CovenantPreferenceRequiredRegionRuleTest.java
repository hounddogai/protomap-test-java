package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantPreferenceRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        CovenantPreferenceRequiredRegionRule rule = new CovenantPreferenceRequiredRegionRule("covenant preference needs a value");
        CovenantPreference item = CovenantPreferences.newCovenantPreference("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
