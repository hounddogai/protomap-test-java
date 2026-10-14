package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CovenantBudgetRequiredTitleRule rule = new CovenantBudgetRequiredTitleRule("covenant budget needs a value");
        CovenantBudget item = CovenantBudgets.newCovenantBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
