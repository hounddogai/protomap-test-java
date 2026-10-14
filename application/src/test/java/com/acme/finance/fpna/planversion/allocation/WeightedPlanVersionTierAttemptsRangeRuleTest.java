package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        WeightedPlanVersionTierAttemptsRangeRule rule = new WeightedPlanVersionTierAttemptsRangeRule(32, 86400);
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
