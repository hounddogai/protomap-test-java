package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalPolicyWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RegionalJournalPolicyWindowDaysRangeRule rule = new RegionalJournalPolicyWindowDaysRangeRule(64, 255);
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
