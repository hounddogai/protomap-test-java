package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationQuotaLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ReconciliationQuotaLedgerCodeLengthRule rule = new ReconciliationQuotaLedgerCodeLengthRule(32);
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
