package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityTemplateRequiredCodeRule rule = new LiquidityTemplateRequiredCodeRule("liquidity template needs an entry");
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
