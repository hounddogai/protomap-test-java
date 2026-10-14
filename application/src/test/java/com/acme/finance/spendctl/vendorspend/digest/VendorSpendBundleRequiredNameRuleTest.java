package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        VendorSpendBundleRequiredNameRule rule = new VendorSpendBundleRequiredNameRule("vendor spend bundle needs an entry");
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
