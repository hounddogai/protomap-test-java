package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMilestoneRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LiquidityMilestoneRequiredTitleRule rule = new LiquidityMilestoneRequiredTitleRule("liquidity milestone needs a value");
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
