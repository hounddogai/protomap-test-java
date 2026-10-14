package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPolicyTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PoolPolicyTitleLengthRule rule = new PoolPolicyTitleLengthRule(255);
        PoolPolicy item = PoolPolicies.newPoolPolicy("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
