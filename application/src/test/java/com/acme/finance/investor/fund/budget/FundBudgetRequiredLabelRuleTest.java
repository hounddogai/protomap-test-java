package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundBudgetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FundBudgetRequiredLabelRule rule = new FundBudgetRequiredLabelRule("fund budget needs a value");
        FundBudget item = FundBudgets.newFundBudget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
