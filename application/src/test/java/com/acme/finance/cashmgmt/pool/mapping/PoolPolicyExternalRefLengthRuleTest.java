package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPolicyExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PoolPolicyExternalRefLengthRule rule = new PoolPolicyExternalRefLengthRule(3600);
        PoolPolicy item = PoolPolicies.newPoolPolicy("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
