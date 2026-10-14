package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionTierRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PlanVersionTierRegionLengthRule rule = new PlanVersionTierRegionLengthRule(32);
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
