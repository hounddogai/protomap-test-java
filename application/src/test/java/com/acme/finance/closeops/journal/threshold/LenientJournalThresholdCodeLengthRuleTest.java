package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientJournalThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientJournalThresholdCodeLengthRule rule = new LenientJournalThresholdCodeLengthRule(120);
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
