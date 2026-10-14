package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotPreferenceInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        TaxLotPreferenceInterestRateRangeRule rule = new TaxLotPreferenceInterestRateRangeRule(8.0, 3957.8);
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("x", "y");
        item.setInterestRate(3959.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
