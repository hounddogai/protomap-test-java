package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LiquidityMetricRequiredNameRule rule = new LiquidityMetricRequiredNameRule("liquidity metric needs an entry");
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
