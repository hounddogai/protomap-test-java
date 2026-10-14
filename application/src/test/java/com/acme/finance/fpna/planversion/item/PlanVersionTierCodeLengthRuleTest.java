package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionTierCodeLengthRule rule = new PlanVersionTierCodeLengthRule(16);
        PlanVersionTier item = PlanVersionTiers.newPlanVersionTier("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
