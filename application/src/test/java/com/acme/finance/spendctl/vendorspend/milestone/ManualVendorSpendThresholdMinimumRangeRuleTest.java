package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ManualVendorSpendThresholdMinimumRangeRule rule = new ManualVendorSpendThresholdMinimumRangeRule(2.2, 969.4);
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("x", "y");
        item.setMinimum(970.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
