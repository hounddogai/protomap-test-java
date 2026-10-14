package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedLiquidityPolicyLabelLengthRule rule = new CappedLiquidityPolicyLabelLengthRule(255);
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
