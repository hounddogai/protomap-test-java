package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalThresholdRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        JournalThresholdRateRangeRule rule = new JournalThresholdRateRangeRule(8.7, 4419.5);
        JournalThreshold item = JournalThresholds.newJournalThreshold("x", "y");
        item.setRate(4421.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
