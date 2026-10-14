package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionTierWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PlanVersionTierWindowDaysRangeRule rule = new PlanVersionTierWindowDaysRangeRule(120, 86400);
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
