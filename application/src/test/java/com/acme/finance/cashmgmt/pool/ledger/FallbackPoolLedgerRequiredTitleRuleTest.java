package com.acme.finance.cashmgmt.pool.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPoolLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackPoolLedgerRequiredTitleRule rule = new FallbackPoolLedgerRequiredTitleRule("fallback pool ledger needs this field");
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
