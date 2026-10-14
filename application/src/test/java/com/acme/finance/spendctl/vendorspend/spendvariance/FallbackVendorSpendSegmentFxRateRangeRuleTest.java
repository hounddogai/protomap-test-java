package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVendorSpendSegmentFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        FallbackVendorSpendSegmentFxRateRangeRule rule = new FallbackVendorSpendSegmentFxRateRangeRule(3.0, 3003.6);
        FallbackVendorSpendSegment item = FallbackVendorSpendSegments.newFallbackVendorSpendSegment("x", "y");
        item.setFxRate(3005.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
