package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPreferenceLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        FilingPreferenceLimitRangeRule rule = new FilingPreferenceLimitRangeRule(32, 64);
        FilingPreference item = FilingPreferences.newFilingPreference("x", "y");
        item.setLimit(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
