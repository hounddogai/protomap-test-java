package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFundSnapshotInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        StrictFundSnapshotInvoiceRefLengthRule rule = new StrictFundSnapshotInvoiceRefLengthRule(64);
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("x", "y");
        item.setInvoiceRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
