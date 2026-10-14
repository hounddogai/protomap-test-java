package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavBudgetCodeLengthRule rule = new NavBudgetCodeLengthRule(255);
        NavBudget item = NavBudgets.newNavBudget("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
