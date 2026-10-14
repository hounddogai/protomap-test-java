package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientPlanVersionAdjustmentTitleLengthRule rule = new LenientPlanVersionAdjustmentTitleLengthRule(1000);
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
