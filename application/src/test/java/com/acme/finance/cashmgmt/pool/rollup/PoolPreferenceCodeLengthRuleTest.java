package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolPreferenceCodeLengthRule rule = new PoolPreferenceCodeLengthRule(32);
        PoolPreference item = PoolPreferences.newPoolPreference("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
