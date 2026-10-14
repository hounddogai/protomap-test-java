package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackPoolPolicyRequiredTitleRule rule = new FallbackPoolPolicyRequiredTitleRule("fallback pool policy needs an entry");
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
