package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingPreferenceRequiredNameRule rule = new FilingPreferenceRequiredNameRule("filing preference needs an entry");
        FilingPreference item = FilingPreferences.newFilingPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
