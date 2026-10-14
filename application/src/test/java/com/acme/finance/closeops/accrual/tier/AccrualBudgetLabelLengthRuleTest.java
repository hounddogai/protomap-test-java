package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AccrualBudgetLabelLengthRule rule = new AccrualBudgetLabelLengthRule(255);
        AccrualBudget item = AccrualBudgets.newAccrualBudget("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
