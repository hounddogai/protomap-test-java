package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedVendorSpendSummaryRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        CappedVendorSpendSummaryRegionLengthRule rule = new CappedVendorSpendSummaryRegionLengthRule(64);
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("x", "y");
        item.setRegion("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
