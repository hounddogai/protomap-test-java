package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualHeadcountPlanPreferenceRequiredCodeRule rule = new ManualHeadcountPlanPreferenceRequiredCodeRule("manual headcount plan preference needs this field");
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
