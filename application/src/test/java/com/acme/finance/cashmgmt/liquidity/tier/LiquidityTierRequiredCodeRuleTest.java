package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityTierRequiredCodeRule rule = new LiquidityTierRequiredCodeRule("liquidity tier needs a value");
        LiquidityTier item = LiquidityTiers.newLiquidityTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
