package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackVendorSpendSegmentLabelLengthRule rule = new FallbackVendorSpendSegmentLabelLengthRule(255);
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
