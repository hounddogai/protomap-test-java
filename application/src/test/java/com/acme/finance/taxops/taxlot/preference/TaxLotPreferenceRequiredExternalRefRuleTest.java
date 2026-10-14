package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotPreferenceRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        TaxLotPreferenceRequiredExternalRefRule rule = new TaxLotPreferenceRequiredExternalRefRule("tax lot preference needs a value");
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
