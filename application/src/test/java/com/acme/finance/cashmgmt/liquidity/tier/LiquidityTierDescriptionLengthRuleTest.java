package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityTierDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        LiquidityTierDescriptionLengthRule rule = new LiquidityTierDescriptionLengthRule(3600);
        LiquidityTier item = LiquidityTiers.newLiquidityTier("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
