package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionPreferenceBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PlanVersionPreferenceBatchSizeRangeRule rule = new PlanVersionPreferenceBatchSizeRangeRule(32, 86400);
        PlanVersionPreference item = PlanVersionPreferences.newPlanVersionPreference("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
