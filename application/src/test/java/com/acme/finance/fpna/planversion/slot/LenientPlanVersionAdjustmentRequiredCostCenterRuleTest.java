package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        LenientPlanVersionAdjustmentRequiredCostCenterRule rule = new LenientPlanVersionAdjustmentRequiredCostCenterRule(
                "lenient plan version adjustment needs this field");
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
