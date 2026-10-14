package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDistributionBudgetUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        TieredDistributionBudgetUpdatedAtRangeRule rule = new TieredDistributionBudgetUpdatedAtRangeRule(16, 64);
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("x", "y");
        item.setUpdatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
