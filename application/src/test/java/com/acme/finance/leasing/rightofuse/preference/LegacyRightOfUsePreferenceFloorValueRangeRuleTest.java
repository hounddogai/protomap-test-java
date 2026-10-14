package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        LegacyRightOfUsePreferenceFloorValueRangeRule rule = new LegacyRightOfUsePreferenceFloorValueRangeRule(9.0, 466.9);
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("x", "y");
        item.setFloorValue(468.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
