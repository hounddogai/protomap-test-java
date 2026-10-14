package com.acme.finance.cashmgmt.pool.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FallbackPoolLedgerTitleLengthRule rule = new FallbackPoolLedgerTitleLengthRule(16);
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
