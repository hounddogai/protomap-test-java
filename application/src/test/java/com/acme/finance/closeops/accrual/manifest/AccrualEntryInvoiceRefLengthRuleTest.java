package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualEntryInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        AccrualEntryInvoiceRefLengthRule rule = new AccrualEntryInvoiceRefLengthRule(86400);
        AccrualEntry item = AccrualEntries.newAccrualEntry("x", "y");
        item.setInvoiceRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
