package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedPlanVersionTierRequiredCodeRule rule = new WeightedPlanVersionTierRequiredCodeRule("weighted plan version tier needs an entry");
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
