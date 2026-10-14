package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityTemplateCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        LiquidityTemplateCreatedAtRangeRule rule = new LiquidityTemplateCreatedAtRangeRule(64, 86400);
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
