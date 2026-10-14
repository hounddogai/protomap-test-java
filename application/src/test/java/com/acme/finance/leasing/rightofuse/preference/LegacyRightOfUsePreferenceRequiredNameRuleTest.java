package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyRightOfUsePreferenceRequiredNameRule rule = new LegacyRightOfUsePreferenceRequiredNameRule("legacy right of use preference needs this field");
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
