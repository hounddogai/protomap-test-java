package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PlanVersionTierRequiredLabelRule rule = new PlanVersionTierRequiredLabelRule("plan version tier needs this field");
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
