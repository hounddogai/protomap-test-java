package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingPreferenceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FilingPreferenceLabelLengthRule rule = new FilingPreferenceLabelLengthRule(120);
        FilingPreference item = FilingPreferences.newFilingPreference("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
