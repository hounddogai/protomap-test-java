package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineBudgetSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CreditLineBudgetSummaryLengthRule rule = new CreditLineBudgetSummaryLengthRule(255);
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
