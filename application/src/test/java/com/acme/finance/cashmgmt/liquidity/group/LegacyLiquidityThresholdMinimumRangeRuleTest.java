package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyLiquidityThresholdMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        LegacyLiquidityThresholdMinimumRangeRule rule = new LegacyLiquidityThresholdMinimumRangeRule(7.5, 3773.4);
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("x", "y");
        item.setMinimum(3774.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
