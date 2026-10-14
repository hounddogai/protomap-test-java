package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLiquidityMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualLiquidityMetricCodeLengthRule rule = new ManualLiquidityMetricCodeLengthRule(64);
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
