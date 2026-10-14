package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingBudgetRequiredCodeRule rule = new FilingBudgetRequiredCodeRule("filing budget needs this field");
        FilingBudget item = FilingBudgets.newFilingBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
