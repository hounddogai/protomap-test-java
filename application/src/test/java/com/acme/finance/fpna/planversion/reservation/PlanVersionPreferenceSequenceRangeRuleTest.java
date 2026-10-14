package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPreferenceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PlanVersionPreferenceSequenceRangeRule rule = new PlanVersionPreferenceSequenceRangeRule(120, 86400);
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
