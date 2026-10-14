package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VendorSpendSegmentRequiredLabelRule rule = new VendorSpendSegmentRequiredLabelRule("vendor spend segment needs this field");
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
