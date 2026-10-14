package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquiditySummaryCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        LiquiditySummaryCeilingRangeRule rule = new LiquiditySummaryCeilingRangeRule(5.2, 3182.3);
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("x", "y");
        item.setCeiling(3183.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
