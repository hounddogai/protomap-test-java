package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LiquidityPreferenceNameLengthRule rule = new LiquidityPreferenceNameLengthRule(64);
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
