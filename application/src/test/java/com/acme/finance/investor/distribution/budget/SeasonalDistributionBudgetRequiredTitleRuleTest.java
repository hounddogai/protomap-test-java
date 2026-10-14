package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalDistributionBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalDistributionBudgetRequiredTitleRule rule = new SeasonalDistributionBudgetRequiredTitleRule("seasonal distribution budget needs this field");
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
