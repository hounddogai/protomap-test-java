package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendPreferenceWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        VendorSpendPreferenceWeightRangeRule rule = new VendorSpendPreferenceWeightRangeRule(0.3, 3715.4);
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("x", "y");
        item.setWeight(3716.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
