package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CappedLiquidityVarianceTenorDaysRangeRule rule = new CappedLiquidityVarianceTenorDaysRangeRule(64, 255);
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
