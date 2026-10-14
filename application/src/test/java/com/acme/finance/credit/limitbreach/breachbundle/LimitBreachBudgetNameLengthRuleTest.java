package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LimitBreachBudgetNameLengthRule rule = new LimitBreachBudgetNameLengthRule(32);
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
