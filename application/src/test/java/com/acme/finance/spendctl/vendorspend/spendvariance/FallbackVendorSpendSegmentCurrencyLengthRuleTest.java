package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        FallbackVendorSpendSegmentCurrencyLengthRule rule = new FallbackVendorSpendSegmentCurrencyLengthRule(64);
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("x", "y");
        item.setCurrency("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
