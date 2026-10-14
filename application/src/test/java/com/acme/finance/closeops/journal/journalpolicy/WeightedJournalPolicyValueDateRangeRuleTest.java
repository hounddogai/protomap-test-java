package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPolicyValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        WeightedJournalPolicyValueDateRangeRule rule = new WeightedJournalPolicyValueDateRangeRule(255, 1000);
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
