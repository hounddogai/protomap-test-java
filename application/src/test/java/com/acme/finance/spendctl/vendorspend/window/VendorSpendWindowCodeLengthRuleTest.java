package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendWindowCodeLengthRule rule = new VendorSpendWindowCodeLengthRule(1000);
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
