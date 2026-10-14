package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingSnapshotInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        FilingSnapshotInvoiceRefLengthRule rule = new FilingSnapshotInvoiceRefLengthRule(255);
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("x", "y");
        item.setInvoiceRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
