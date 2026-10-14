package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityExceptionRequiredCodeRule rule = new LiquidityExceptionRequiredCodeRule("liquidity exception needs a value");
        LiquidityException item = LiquidityExceptions.newLiquidityException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
