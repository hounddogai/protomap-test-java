package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LiquidityMetricNameLengthRule rule = new LiquidityMetricNameLengthRule(255);
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
