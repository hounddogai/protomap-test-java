package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLiquidityMetricRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ManualLiquidityMetricRequiredCostCenterRule rule = new ManualLiquidityMetricRequiredCostCenterRule("manual liquidity metric needs an entry");
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
