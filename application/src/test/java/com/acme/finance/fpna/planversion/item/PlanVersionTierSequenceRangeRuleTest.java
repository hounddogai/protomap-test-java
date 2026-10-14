package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionTierSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PlanVersionTierSequenceRangeRule rule = new PlanVersionTierSequenceRangeRule(120, 3600);
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
