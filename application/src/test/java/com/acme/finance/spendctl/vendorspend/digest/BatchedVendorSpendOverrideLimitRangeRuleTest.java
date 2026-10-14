package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendOverrideLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        BatchedVendorSpendOverrideLimitRangeRule rule = new BatchedVendorSpendOverrideLimitRangeRule(80, 86400);
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
