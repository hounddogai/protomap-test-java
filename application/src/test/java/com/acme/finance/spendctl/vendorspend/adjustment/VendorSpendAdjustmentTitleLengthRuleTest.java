package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VendorSpendAdjustmentTitleLengthRule rule = new VendorSpendAdjustmentTitleLengthRule(1000);
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
