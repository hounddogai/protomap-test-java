package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLiquidityMetricAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ManualLiquidityMetricAmountRangeRule rule = new ManualLiquidityMetricAmountRangeRule(1.5, 1420.1);
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("x", "y");
        item.setAmount(1421.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
