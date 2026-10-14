package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalEstimateThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        JournalEstimateThresholdRangeRule rule = new JournalEstimateThresholdRangeRule(9.9, 1450.7);
        JournalEstimate item = JournalEstimates.newJournalEstimate("x", "y");
        item.setThreshold(1452.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
