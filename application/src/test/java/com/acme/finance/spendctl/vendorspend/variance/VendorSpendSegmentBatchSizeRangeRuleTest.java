package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendSegmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        VendorSpendSegmentBatchSizeRangeRule rule = new VendorSpendSegmentBatchSizeRangeRule(3600, 86400);
        VendorSpendSegment item = VendorSpendSegments.newVendorSpendSegment("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
