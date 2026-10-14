package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingBudgetCodeLengthRule rule = new FilingBudgetCodeLengthRule(3600);
        FilingBudget item = FilingBudgets.newFilingBudget("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
