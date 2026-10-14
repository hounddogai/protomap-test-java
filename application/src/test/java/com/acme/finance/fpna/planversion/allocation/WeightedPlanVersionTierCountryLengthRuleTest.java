package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedPlanVersionTierCountryLengthRule rule = new WeightedPlanVersionTierCountryLengthRule(32);
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
