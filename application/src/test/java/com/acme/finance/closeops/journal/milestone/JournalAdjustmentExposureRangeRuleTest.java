package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAdjustmentExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        JournalAdjustmentExposureRangeRule rule = new JournalAdjustmentExposureRangeRule(8.0, 4174.0);
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("x", "y");
        item.setExposure(4175.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
