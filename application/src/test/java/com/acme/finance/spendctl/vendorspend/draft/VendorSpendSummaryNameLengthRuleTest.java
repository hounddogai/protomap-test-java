package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VendorSpendSummaryNameLengthRule rule = new VendorSpendSummaryNameLengthRule(120);
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
