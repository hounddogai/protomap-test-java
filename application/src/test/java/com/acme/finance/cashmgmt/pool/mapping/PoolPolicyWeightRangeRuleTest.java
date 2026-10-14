package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolPolicyWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        PoolPolicyWeightRangeRule rule = new PoolPolicyWeightRangeRule(5.3, 4536.1);
        PoolPolicy item = PoolPolicies.newPoolPolicy("x", "y");
        item.setWeight(4537.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
