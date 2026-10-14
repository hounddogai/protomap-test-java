package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingPlanVersionBudgetLabelLengthRule rule = new PendingPlanVersionBudgetLabelLengthRule(1000);
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
