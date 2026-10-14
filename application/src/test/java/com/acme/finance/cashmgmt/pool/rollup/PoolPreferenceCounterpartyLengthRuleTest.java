package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPreferenceCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        PoolPreferenceCounterpartyLengthRule rule = new PoolPreferenceCounterpartyLengthRule(32);
        PoolPreference item = PoolPreferences.newPoolPreference("x", "y");
        item.setCounterparty("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
