package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBudgetGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PlanVersionBudgetGraceDaysRangeRule rule = new PlanVersionBudgetGraceDaysRangeRule(80, 120);
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
