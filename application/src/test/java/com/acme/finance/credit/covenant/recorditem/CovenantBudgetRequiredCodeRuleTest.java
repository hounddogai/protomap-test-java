package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantBudgetRequiredCodeRule rule = new CovenantBudgetRequiredCodeRule("covenant budget needs a value");
        CovenantBudget item = CovenantBudgets.newCovenantBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
