package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalDistributionBudgetFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SeasonalDistributionBudgetFloorValueRangeRule rule = new SeasonalDistributionBudgetFloorValueRangeRule(6.1, 3627.2);
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("x", "y");
        item.setFloorValue(3628.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
