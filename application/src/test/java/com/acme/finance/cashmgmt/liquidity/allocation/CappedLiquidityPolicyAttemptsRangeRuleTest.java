package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CappedLiquidityPolicyAttemptsRangeRule rule = new CappedLiquidityPolicyAttemptsRangeRule(64, 1000);
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
