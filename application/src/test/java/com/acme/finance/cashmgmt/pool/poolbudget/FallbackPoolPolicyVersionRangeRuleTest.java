package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        FallbackPoolPolicyVersionRangeRule rule = new FallbackPoolPolicyVersionRangeRule(80, 255);
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
