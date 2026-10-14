package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVendorSpendThresholdApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TieredVendorSpendThresholdApprovalLimitRangeRule rule = new TieredVendorSpendThresholdApprovalLimitRangeRule(6.4, 4909.9);
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("x", "y");
        item.setApprovalLimit(4911.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
