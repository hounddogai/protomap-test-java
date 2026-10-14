package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolPolicyEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PoolPolicyEndsAtRangeRule rule = new PoolPolicyEndsAtRangeRule(16, 86400);
        PoolPolicy item = PoolPolicies.newPoolPolicy("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
