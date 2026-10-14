package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        GlobalPlanVersionPreferenceRequiredExternalRefRule rule = new GlobalPlanVersionPreferenceRequiredExternalRefRule(
                "global plan version preference needs this field");
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
