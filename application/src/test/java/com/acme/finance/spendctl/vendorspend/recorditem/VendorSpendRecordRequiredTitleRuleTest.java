package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        VendorSpendRecordRequiredTitleRule rule = new VendorSpendRecordRequiredTitleRule("vendor spend record needs a value");
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
