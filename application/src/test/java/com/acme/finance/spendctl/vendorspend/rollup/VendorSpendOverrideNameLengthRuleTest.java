package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendOverrideNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VendorSpendOverrideNameLengthRule rule = new VendorSpendOverrideNameLengthRule(255);
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
