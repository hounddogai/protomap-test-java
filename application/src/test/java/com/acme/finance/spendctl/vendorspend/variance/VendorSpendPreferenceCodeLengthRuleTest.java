package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VendorSpendPreferenceCodeLengthRule rule = new VendorSpendPreferenceCodeLengthRule(120);
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
