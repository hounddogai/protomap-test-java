package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackVendorSpendSegmentCodeLengthRule rule = new FallbackVendorSpendSegmentCodeLengthRule(86400);
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
