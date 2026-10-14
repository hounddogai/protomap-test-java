package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSummaryRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        VendorSpendSummaryRequiredSegmentRule rule = new VendorSpendSummaryRequiredSegmentRule("vendor spend summary needs a value");
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
