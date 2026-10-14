package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedJournalPolicyTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedJournalPolicyTitleLengthRule rule = new WeightedJournalPolicyTitleLengthRule(3600);
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
