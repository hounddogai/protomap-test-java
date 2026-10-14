package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDeferralRecordInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        CappedDeferralRecordInvoiceRefLengthRule rule = new CappedDeferralRecordInvoiceRefLengthRule(32);
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
