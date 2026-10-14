package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        GlobalVendorSpendBundleQuantityRangeRule rule = new GlobalVendorSpendBundleQuantityRangeRule(80, 1000);
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
