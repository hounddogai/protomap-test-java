package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredVendorSpendThresholdNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredVendorSpendThresholdNameLengthRule rule = new TieredVendorSpendThresholdNameLengthRule(255);
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
