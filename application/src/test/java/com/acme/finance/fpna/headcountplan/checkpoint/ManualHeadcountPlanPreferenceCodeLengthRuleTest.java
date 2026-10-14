package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualHeadcountPlanPreferenceCodeLengthRule rule = new ManualHeadcountPlanPreferenceCodeLengthRule(255);
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
