package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendBundleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VendorSpendBundleNameLengthRule rule = new VendorSpendBundleNameLengthRule(32);
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
