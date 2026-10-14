package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        TaxReturnPreferenceRequiredUnitRule rule = new TaxReturnPreferenceRequiredUnitRule("tax return preference needs a value");
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
