package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        WeightedLiquidityProfileFxRateRangeRule rule = new WeightedLiquidityProfileFxRateRangeRule(2.8, 2718.7);
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("x", "y");
        item.setFxRate(2720.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
