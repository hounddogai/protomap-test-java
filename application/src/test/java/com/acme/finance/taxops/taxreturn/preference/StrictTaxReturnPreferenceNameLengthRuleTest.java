package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictTaxReturnPreferenceNameLengthRule rule = new StrictTaxReturnPreferenceNameLengthRule(3600);
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
