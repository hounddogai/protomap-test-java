package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundBudgetRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        FundBudgetRequiredCountryRule rule = new FundBudgetRequiredCountryRule("fund budget needs an entry");
        FundBudget item = FundBudgets.newFundBudget("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
