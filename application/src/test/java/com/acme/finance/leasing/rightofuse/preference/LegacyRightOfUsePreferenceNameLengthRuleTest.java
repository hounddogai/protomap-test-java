package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyRightOfUsePreferenceNameLengthRule rule = new LegacyRightOfUsePreferenceNameLengthRule(86400);
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
