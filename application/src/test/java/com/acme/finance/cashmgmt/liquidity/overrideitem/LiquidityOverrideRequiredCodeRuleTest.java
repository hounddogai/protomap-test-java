package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityOverrideRequiredCodeRule rule = new LiquidityOverrideRequiredCodeRule("liquidity override needs an entry");
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
