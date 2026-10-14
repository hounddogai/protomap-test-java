package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPlanVersionPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalPlanVersionPreferenceRequiredCodeRule rule = new GlobalPlanVersionPreferenceRequiredCodeRule("global plan version preference needs an entry");
        GlobalPlanVersionPreference item = GlobalPlanVersionPreferences.newGlobalPlanVersionPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
