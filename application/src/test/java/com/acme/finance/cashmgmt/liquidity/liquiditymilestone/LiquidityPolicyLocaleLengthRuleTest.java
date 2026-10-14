package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPolicyLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        LiquidityPolicyLocaleLengthRule rule = new LiquidityPolicyLocaleLengthRule(255);
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("x", "y");
        item.setLocale("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
