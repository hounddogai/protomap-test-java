package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ReconciliationLedgerRequiredNameRule rule = new ReconciliationLedgerRequiredNameRule("reconciliation ledger needs this field");
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
