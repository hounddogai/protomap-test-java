package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        FallbackHeadcountPlanBudgetThresholdRangeRule rule = new FallbackHeadcountPlanBudgetThresholdRangeRule(6.4, 888.4);
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("x", "y");
        item.setThreshold(889.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
