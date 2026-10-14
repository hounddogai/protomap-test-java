package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityMilestoneRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        LiquidityMilestoneRequiredLocaleRule rule = new LiquidityMilestoneRequiredLocaleRule("liquidity milestone needs a value");
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
