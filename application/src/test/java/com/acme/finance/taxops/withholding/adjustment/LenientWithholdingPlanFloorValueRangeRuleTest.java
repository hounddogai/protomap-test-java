package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientWithholdingPlanFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        LenientWithholdingPlanFloorValueRangeRule rule = new LenientWithholdingPlanFloorValueRangeRule(2.7, 3612.7);
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("x", "y");
        item.setFloorValue(3614.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
