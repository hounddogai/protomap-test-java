package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PendingPlanVersionBudgetRatioRangeRule rule = new PendingPlanVersionBudgetRatioRangeRule(2.2, 3509.2);
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("x", "y");
        item.setRatio(3510.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
