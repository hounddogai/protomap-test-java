package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPolicyChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PoolPolicyChannelLengthRule rule = new PoolPolicyChannelLengthRule(64);
        PoolPolicy item = PoolPolicies.newPoolPolicy("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
