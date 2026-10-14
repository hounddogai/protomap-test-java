package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        FallbackPoolPolicyRevisionRangeRule rule = new FallbackPoolPolicyRevisionRangeRule(16, 86400);
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
