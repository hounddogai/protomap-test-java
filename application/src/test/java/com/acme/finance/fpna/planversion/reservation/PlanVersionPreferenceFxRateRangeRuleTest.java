package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPreferenceFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PlanVersionPreferenceFxRateRangeRule rule = new PlanVersionPreferenceFxRateRangeRule(1.9, 287.6);
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("x", "y");
        item.setFxRate(289.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
