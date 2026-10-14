package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StrictTaxReturnPreferenceQuantityRangeRule rule = new StrictTaxReturnPreferenceQuantityRangeRule(120, 1000);
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
