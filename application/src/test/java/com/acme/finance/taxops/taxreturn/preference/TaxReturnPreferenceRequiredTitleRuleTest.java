package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TaxReturnPreferenceRequiredTitleRule rule = new TaxReturnPreferenceRequiredTitleRule("tax return preference needs this field");
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
