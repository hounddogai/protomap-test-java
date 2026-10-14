package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ManualVendorSpendThresholdCostCenterLengthRule rule = new ManualVendorSpendThresholdCostCenterLengthRule(16);
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("x", "y");
        item.setCostCenter("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
