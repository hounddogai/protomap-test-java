package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverRecordInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        GlobalDriverRecordInvoiceRefLengthRule rule = new GlobalDriverRecordInvoiceRefLengthRule(32);
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
