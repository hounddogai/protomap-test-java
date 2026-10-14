package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        DefaultLiquidityRollupCostRangeRule rule = new DefaultLiquidityRollupCostRangeRule(6.2, 4956.7);
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("x", "y");
        item.setCost(4958.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
