package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLiquidityMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualLiquidityMetricNameLengthRule rule = new ManualLiquidityMetricNameLengthRule(1000);
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
