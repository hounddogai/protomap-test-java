package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPolicyRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        LiquidityPolicyRequiredPhoneRule rule = new LiquidityPolicyRequiredPhoneRule("liquidity policy needs a value");
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
