package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanPreferenceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualHeadcountPlanPreferenceTitleLengthRule rule = new ManualHeadcountPlanPreferenceTitleLengthRule(120);
        ManualHeadcountPlanPreference item = ManualHeadcountPlanPreferences.newManualHeadcountPlanPreference("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
