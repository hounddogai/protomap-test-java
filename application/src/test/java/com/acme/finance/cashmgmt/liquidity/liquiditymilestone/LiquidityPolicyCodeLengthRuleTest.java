package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LiquidityPolicyCodeLengthRule rule = new LiquidityPolicyCodeLengthRule(16);
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
