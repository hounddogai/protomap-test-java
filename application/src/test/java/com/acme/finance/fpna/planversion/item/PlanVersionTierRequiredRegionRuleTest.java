package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionTierRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PlanVersionTierRequiredRegionRule rule = new PlanVersionTierRequiredRegionRule("plan version tier needs a value");
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
