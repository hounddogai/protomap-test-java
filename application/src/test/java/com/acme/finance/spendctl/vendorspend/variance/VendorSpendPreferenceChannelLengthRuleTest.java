package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendPreferenceChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        VendorSpendPreferenceChannelLengthRule rule = new VendorSpendPreferenceChannelLengthRule(32);
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
