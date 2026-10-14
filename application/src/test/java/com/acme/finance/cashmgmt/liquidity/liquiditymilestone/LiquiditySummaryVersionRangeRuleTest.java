package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquiditySummaryVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LiquiditySummaryVersionRangeRule rule = new LiquiditySummaryVersionRangeRule(16, 255);
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
