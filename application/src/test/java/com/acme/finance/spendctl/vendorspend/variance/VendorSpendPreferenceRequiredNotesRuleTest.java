package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendPreferenceRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        VendorSpendPreferenceRequiredNotesRule rule = new VendorSpendPreferenceRequiredNotesRule("vendor spend preference needs this field");
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
