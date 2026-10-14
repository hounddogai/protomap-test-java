package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationCycleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ReconciliationCycleRequiredInvoiceRefRule rule = new ReconciliationCycleRequiredInvoiceRefRule("reconciliation cycle needs a value");
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
