package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseBudgetCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RegionalRightOfUseBudgetCostRangeRule rule = new RegionalRightOfUseBudgetCostRangeRule(1.9, 1920.8);
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("x", "y");
        item.setCost(1922.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
