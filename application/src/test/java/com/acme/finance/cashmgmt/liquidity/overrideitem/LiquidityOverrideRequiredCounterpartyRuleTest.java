package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityOverrideRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LiquidityOverrideRequiredCounterpartyRule rule = new LiquidityOverrideRequiredCounterpartyRule("liquidity override needs a value");
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
