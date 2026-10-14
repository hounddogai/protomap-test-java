package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPlanVersionAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientPlanVersionAdjustmentRequiredTitleRule rule = new LenientPlanVersionAdjustmentRequiredTitleRule("lenient plan version adjustment needs this field");
        LenientPlanVersionAdjustment item = LenientPlanVersionAdjustments.newLenientPlanVersionAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
