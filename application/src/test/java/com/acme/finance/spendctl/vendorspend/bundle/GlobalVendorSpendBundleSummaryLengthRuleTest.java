package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        GlobalVendorSpendBundleSummaryLengthRule rule = new GlobalVendorSpendBundleSummaryLengthRule(120);
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("x", "y");
        item.setSummary("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
