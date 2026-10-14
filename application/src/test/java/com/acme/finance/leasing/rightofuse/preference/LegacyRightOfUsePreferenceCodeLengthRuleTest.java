package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyRightOfUsePreferenceCodeLengthRule rule = new LegacyRightOfUsePreferenceCodeLengthRule(3600);
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
