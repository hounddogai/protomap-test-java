package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LiquidityTemplateCodeLengthRule rule = new LiquidityTemplateCodeLengthRule(32);
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
