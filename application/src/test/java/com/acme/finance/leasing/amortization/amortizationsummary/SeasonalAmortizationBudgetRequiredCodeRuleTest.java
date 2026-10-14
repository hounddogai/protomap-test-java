package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAmortizationBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalAmortizationBudgetRequiredCodeRule rule = new SeasonalAmortizationBudgetRequiredCodeRule("seasonal amortization budget needs an entry");
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
