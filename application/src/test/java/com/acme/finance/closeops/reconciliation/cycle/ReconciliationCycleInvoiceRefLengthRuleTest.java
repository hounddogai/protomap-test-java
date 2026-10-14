package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCycleInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ReconciliationCycleInvoiceRefLengthRule rule = new ReconciliationCycleInvoiceRefLengthRule(1000);
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("x", "y");
        item.setInvoiceRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
