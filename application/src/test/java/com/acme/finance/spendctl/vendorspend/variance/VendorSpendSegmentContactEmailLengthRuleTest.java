package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSegmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        VendorSpendSegmentContactEmailLengthRule rule = new VendorSpendSegmentContactEmailLengthRule(64);
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
