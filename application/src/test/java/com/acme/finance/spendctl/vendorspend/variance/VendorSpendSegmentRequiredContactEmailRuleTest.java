package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSegmentRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        VendorSpendSegmentRequiredContactEmailRule rule = new VendorSpendSegmentRequiredContactEmailRule("vendor spend segment needs a value");
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
