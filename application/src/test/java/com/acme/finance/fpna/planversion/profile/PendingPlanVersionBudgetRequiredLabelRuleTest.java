package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PendingPlanVersionBudgetRequiredLabelRule rule = new PendingPlanVersionBudgetRequiredLabelRule("pending plan version budget needs a value");
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
