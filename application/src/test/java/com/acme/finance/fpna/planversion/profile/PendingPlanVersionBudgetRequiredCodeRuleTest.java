package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingPlanVersionBudgetRequiredCodeRule rule = new PendingPlanVersionBudgetRequiredCodeRule("pending plan version budget needs a value");
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
