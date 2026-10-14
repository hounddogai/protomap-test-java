package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingPreferenceCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        FilingPreferenceCountryLengthRule rule = new FilingPreferenceCountryLengthRule(80);
        FilingPreference item = FilingPreferences.newFilingPreference("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
