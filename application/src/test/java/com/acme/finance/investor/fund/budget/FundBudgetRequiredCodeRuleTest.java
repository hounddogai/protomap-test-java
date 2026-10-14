package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundBudgetRequiredCodeRule rule = new FundBudgetRequiredCodeRule("fund budget needs an entry");
        FundBudget item = FundBudgets.newFundBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
