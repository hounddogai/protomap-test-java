package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        DefaultLiquidityRollupSequenceRangeRule rule = new DefaultLiquidityRollupSequenceRangeRule(16, 64);
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("x", "y");
        item.setSequence(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
