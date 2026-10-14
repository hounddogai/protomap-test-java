package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        CappedLiquidityPolicyLocaleLengthRule rule = new CappedLiquidityPolicyLocaleLengthRule(64);
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
