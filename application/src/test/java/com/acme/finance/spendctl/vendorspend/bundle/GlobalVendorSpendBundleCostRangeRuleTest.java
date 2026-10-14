package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        GlobalVendorSpendBundleCostRangeRule rule = new GlobalVendorSpendBundleCostRangeRule(8.3, 4205.9);
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("x", "y");
        item.setCost(4207.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
