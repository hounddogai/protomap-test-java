package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMilestoneTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LiquidityMilestoneTitleLengthRule rule = new LiquidityMilestoneTitleLengthRule(80);
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
