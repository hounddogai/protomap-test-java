package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LiquidityPreferenceOwnerIdLengthRule rule = new LiquidityPreferenceOwnerIdLengthRule(86400);
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
