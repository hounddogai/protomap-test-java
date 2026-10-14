package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionBudgetRequiredCodeRule rule = new PlanVersionBudgetRequiredCodeRule("plan version budget needs a value");
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
