package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedVendorSpendOverrideCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        BatchedVendorSpendOverrideCategoryLengthRule rule = new BatchedVendorSpendOverrideCategoryLengthRule(3600);
        BatchedVendorSpendOverride item = BatchedVendorSpendOverrides.newBatchedVendorSpendOverride("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
