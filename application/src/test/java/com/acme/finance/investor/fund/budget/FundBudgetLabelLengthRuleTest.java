package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FundBudgetLabelLengthRule rule = new FundBudgetLabelLengthRule(32);
        FundBudget item = FundBudgets.newFundBudget("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
