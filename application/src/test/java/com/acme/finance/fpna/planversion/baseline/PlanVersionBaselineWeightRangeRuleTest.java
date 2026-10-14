package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBaselineWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        PlanVersionBaselineWeightRangeRule rule = new PlanVersionBaselineWeightRangeRule(2.4, 84.0);
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("x", "y");
        item.setWeight(85.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
