package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPreferencePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        FilingPreferencePriorityRangeRule rule = new FilingPreferencePriorityRangeRule(120, 3600);
        FilingPreference item = FilingPreferences.newFilingPreference("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
