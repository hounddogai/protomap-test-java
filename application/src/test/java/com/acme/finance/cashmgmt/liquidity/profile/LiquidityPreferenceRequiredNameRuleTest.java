package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LiquidityPreferenceRequiredNameRule rule = new LiquidityPreferenceRequiredNameRule("liquidity preference needs an entry");
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
