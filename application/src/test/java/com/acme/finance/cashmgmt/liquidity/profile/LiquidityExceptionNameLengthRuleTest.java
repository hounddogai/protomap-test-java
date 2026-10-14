package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LiquidityExceptionNameLengthRule rule = new LiquidityExceptionNameLengthRule(86400);
        LiquidityException item = LiquidityExceptions.newLiquidityException("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
