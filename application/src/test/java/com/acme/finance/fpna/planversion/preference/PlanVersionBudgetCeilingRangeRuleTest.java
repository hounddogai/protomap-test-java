package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBudgetCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PlanVersionBudgetCeilingRangeRule rule = new PlanVersionBudgetCeilingRangeRule(5.1, 4466.5);
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("x", "y");
        item.setCeiling(4468.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
