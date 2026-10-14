package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityTierEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        LiquidityTierEntityCodeLengthRule rule = new LiquidityTierEntityCodeLengthRule(1000);
        LiquidityTier item = LiquidityTiers.newLiquidityTier("x", "y");
        item.setEntityCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
