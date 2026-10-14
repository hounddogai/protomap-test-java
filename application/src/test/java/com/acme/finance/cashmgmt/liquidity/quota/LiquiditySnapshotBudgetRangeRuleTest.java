package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquiditySnapshotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        LiquiditySnapshotBudgetRangeRule rule = new LiquiditySnapshotBudgetRangeRule(1.5, 4613.9);
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("x", "y");
        item.setBudget(4615.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
