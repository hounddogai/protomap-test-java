package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBundleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        VendorSpendBundleAmountRangeRule rule = new VendorSpendBundleAmountRangeRule(4.0, 4578.7);
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("x", "y");
        item.setAmount(4580.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
