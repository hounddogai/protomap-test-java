package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPreferenceWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        FilingPreferenceWeightRangeRule rule = new FilingPreferenceWeightRangeRule(9.7, 1554.1);
        FilingPreference item = FilingPreferences.newFilingPreference("x", "y");
        item.setWeight(1555.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
