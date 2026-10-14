package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionGroupRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PlanVersionGroupRatioRangeRule rule = new PlanVersionGroupRatioRangeRule(3.7, 4839.7);
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("x", "y");
        item.setRatio(4841.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
