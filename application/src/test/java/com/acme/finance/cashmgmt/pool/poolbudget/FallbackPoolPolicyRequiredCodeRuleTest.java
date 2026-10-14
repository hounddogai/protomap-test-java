package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackPoolPolicyRequiredCodeRule rule = new FallbackPoolPolicyRequiredCodeRule("fallback pool policy needs this field");
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
