package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationLedgerNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReconciliationLedgerNameLengthRule rule = new ReconciliationLedgerNameLengthRule(64);
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
