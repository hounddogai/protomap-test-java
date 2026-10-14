package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyLiquidityThresholdBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        LegacyLiquidityThresholdBudgetRangeRule rule = new LegacyLiquidityThresholdBudgetRangeRule(9.6, 3603.5);
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("x", "y");
        item.setBudget(3605.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
