package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSummarySegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        VendorSpendSummarySegmentLengthRule rule = new VendorSpendSummarySegmentLengthRule(32);
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("x", "y");
        item.setSegment("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
