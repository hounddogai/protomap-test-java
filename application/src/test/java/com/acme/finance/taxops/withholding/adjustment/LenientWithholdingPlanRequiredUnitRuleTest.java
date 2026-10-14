package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientWithholdingPlanRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LenientWithholdingPlanRequiredUnitRule rule = new LenientWithholdingPlanRequiredUnitRule("lenient withholding plan needs this field");
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
