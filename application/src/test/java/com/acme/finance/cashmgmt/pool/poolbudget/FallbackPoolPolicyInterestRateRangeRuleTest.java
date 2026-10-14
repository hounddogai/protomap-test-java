package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolPolicyInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        FallbackPoolPolicyInterestRateRangeRule rule = new FallbackPoolPolicyInterestRateRangeRule(8.2, 1444.7);
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("x", "y");
        item.setInterestRate(1446.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
