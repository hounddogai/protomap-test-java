package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendAdjustmentCodeLengthRule rule = new VendorSpendAdjustmentCodeLengthRule(255);
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
