package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientJournalThresholdUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LenientJournalThresholdUpdatedAtRangeRule rule = new LenientJournalThresholdUpdatedAtRangeRule(3600, 3600);
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
