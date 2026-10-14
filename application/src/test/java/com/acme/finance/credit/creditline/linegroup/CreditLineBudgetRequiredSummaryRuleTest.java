package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineBudgetRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CreditLineBudgetRequiredSummaryRule rule = new CreditLineBudgetRequiredSummaryRule("credit line budget needs this field");
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
