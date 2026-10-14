package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LiquidityExceptionRequiredNameRule rule = new LiquidityExceptionRequiredNameRule("liquidity exception needs this field");
        LiquidityException item = LiquidityExceptions.newLiquidityException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
