package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TaxReturnPreferenceRequiredChannelRule rule = new TaxReturnPreferenceRequiredChannelRule("tax return preference needs a value");
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
