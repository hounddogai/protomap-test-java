package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        FallbackVendorSpendSegmentRequiredCurrencyRule rule = new FallbackVendorSpendSegmentRequiredCurrencyRule("fallback vendor spend segment needs this field");
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
