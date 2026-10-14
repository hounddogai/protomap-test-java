package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanBudgetBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        HeadcountPlanBudgetBatchSizeRangeRule rule = new HeadcountPlanBudgetBatchSizeRangeRule(120, 86400);
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
