package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolPreferenceRequiredCodeRule rule = new PoolPreferenceRequiredCodeRule("pool preference needs this field");
        PoolPreference item = PoolPreferences.newPoolPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
