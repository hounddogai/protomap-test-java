package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientWithholdingPlanUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        LenientWithholdingPlanUnitLengthRule rule = new LenientWithholdingPlanUnitLengthRule(64);
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("x", "y");
        item.setUnit("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
