package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolPreferenceLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        PoolPreferenceLedgerCodeLengthRule rule = new PoolPreferenceLedgerCodeLengthRule(64);
        PoolPreference item = PoolPreferences.newPoolPreference("x", "y");
        item.setLedgerCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
