package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendSegmentCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        VendorSpendSegmentCeilingRangeRule rule = new VendorSpendSegmentCeilingRangeRule(2.6, 4839.2);
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("x", "y");
        item.setCeiling(4840.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
