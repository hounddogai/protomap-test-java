package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        WeightedPlanVersionTierRequiredCountryRule rule = new WeightedPlanVersionTierRequiredCountryRule("weighted plan version tier needs this field");
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
