package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ManualVendorSpendThresholdOwnerIdLengthRule rule = new ManualVendorSpendThresholdOwnerIdLengthRule(1000);
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
