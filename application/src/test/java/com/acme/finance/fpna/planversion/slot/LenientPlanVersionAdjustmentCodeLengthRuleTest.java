package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientPlanVersionAdjustmentCodeLengthRule rule = new LenientPlanVersionAdjustmentCodeLengthRule(86400);
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
