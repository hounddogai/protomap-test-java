package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendOverrideQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        BatchedVendorSpendOverrideQuantityRangeRule rule = new BatchedVendorSpendOverrideQuantityRangeRule(1000, 86400);
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
