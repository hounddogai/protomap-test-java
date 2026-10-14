package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackPoolPolicyCodeLengthRule rule = new FallbackPoolPolicyCodeLengthRule(80);
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
