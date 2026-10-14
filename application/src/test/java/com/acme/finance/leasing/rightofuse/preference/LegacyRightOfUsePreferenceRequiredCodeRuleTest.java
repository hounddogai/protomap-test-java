package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyRightOfUsePreferenceRequiredCodeRule rule = new LegacyRightOfUsePreferenceRequiredCodeRule("legacy right of use preference needs this field");
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
