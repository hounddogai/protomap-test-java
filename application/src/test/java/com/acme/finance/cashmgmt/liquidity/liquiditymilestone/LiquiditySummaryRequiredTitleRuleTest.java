package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LiquiditySummaryRequiredTitleRule rule = new LiquiditySummaryRequiredTitleRule("liquidity summary needs a value");
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
