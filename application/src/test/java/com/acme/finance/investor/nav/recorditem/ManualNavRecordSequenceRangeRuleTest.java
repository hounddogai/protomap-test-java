package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualNavRecordSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ManualNavRecordSequenceRangeRule rule = new ManualNavRecordSequenceRangeRule(255, 255);
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
