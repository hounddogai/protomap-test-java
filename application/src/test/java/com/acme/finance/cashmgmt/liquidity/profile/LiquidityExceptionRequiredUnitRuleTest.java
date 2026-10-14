package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityExceptionRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LiquidityExceptionRequiredUnitRule rule = new LiquidityExceptionRequiredUnitRule("liquidity exception needs an entry");
        LiquidityException item = LiquidityExceptions.newLiquidityException("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
