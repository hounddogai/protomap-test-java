package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        GlobalVendorSpendBundleFxRateRangeRule rule = new GlobalVendorSpendBundleFxRateRangeRule(0.9, 2362.6);
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("x", "y");
        item.setFxRate(2364.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
