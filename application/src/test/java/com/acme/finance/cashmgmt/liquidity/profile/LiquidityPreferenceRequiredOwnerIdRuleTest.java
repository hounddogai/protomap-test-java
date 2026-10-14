package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        LiquidityPreferenceRequiredOwnerIdRule rule = new LiquidityPreferenceRequiredOwnerIdRule("liquidity preference needs an entry");
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
