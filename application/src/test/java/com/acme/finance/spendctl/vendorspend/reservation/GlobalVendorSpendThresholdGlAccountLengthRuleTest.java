package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        GlobalVendorSpendThresholdGlAccountLengthRule rule = new GlobalVendorSpendThresholdGlAccountLengthRule(16);
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
