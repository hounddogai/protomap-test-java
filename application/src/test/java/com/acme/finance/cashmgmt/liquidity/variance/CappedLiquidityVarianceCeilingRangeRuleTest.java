package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CappedLiquidityVarianceCeilingRangeRule rule = new CappedLiquidityVarianceCeilingRangeRule(6.7, 4231.2);
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("x", "y");
        item.setCeiling(4232.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
