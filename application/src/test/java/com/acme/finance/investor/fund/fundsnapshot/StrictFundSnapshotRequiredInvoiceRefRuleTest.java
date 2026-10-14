package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFundSnapshotRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        StrictFundSnapshotRequiredInvoiceRefRule rule = new StrictFundSnapshotRequiredInvoiceRefRule("strict fund snapshot needs this field");
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
