package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        LenientPlanVersionAdjustmentCostCenterLengthRule rule = new LenientPlanVersionAdjustmentCostCenterLengthRule(3600);
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
