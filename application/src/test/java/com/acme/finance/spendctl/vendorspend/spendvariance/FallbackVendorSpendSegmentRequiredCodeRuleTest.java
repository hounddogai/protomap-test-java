package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackVendorSpendSegmentRequiredCodeRule rule = new FallbackVendorSpendSegmentRequiredCodeRule("fallback vendor spend segment needs this field");
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
