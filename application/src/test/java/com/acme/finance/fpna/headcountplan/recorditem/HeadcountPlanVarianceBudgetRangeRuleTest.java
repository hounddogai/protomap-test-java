package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanVarianceBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        HeadcountPlanVarianceBudgetRangeRule rule = new HeadcountPlanVarianceBudgetRangeRule(0.8, 1223.9);
        HeadcountPlanVariance item = HeadcountPlanVariances.newHeadcountPlanVariance("x", "y");
        item.setBudget(1225.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
