package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendSummaryThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        VendorSpendSummaryThresholdRangeRule rule = new VendorSpendSummaryThresholdRangeRule(1.9, 3406.8);
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("x", "y");
        item.setThreshold(3408.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
