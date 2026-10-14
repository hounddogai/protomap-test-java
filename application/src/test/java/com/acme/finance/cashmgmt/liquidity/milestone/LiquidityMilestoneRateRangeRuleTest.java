package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityMilestoneRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LiquidityMilestoneRateRangeRule rule = new LiquidityMilestoneRateRangeRule(6.9, 2819.7);
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("x", "y");
        item.setRate(2821.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
