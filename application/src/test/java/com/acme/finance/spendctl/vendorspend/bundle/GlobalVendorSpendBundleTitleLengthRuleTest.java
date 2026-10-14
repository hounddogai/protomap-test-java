package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalVendorSpendBundleTitleLengthRule rule = new GlobalVendorSpendBundleTitleLengthRule(64);
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
