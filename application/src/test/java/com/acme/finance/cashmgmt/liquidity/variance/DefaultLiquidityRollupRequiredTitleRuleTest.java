package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DefaultLiquidityRollupRequiredTitleRule rule = new DefaultLiquidityRollupRequiredTitleRule("default liquidity rollup needs a value");
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
