package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAmortizationBudgetGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        SeasonalAmortizationBudgetGraceDaysRangeRule rule = new SeasonalAmortizationBudgetGraceDaysRangeRule(32, 86400);
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
