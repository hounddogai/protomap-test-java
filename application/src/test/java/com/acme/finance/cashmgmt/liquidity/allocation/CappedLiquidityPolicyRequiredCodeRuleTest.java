package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedLiquidityPolicyRequiredCodeRule rule = new CappedLiquidityPolicyRequiredCodeRule("capped liquidity policy needs this field");
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
