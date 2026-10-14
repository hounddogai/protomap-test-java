package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPolicyRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        WeightedJournalPolicyRateRangeRule rule = new WeightedJournalPolicyRateRangeRule(8.7, 2635.2);
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("x", "y");
        item.setRate(2636.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
