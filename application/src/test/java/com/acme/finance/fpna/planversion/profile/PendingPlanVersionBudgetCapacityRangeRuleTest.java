package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PendingPlanVersionBudgetCapacityRangeRule rule = new PendingPlanVersionBudgetCapacityRangeRule(32, 80);
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
