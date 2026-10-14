package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LiquidityOverrideRequiredTitleRule rule = new LiquidityOverrideRequiredTitleRule("liquidity override needs an entry");
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
