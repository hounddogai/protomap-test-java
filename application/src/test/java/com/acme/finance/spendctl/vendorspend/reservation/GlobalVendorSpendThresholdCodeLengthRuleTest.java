package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalVendorSpendThresholdCodeLengthRule rule = new GlobalVendorSpendThresholdCodeLengthRule(86400);
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
