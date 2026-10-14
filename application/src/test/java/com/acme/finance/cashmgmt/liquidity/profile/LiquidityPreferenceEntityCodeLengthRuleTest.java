package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        LiquidityPreferenceEntityCodeLengthRule rule = new LiquidityPreferenceEntityCodeLengthRule(32);
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("x", "y");
        item.setEntityCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
