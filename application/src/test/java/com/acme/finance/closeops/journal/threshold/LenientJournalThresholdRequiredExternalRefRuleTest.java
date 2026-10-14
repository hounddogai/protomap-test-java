package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientJournalThresholdRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        LenientJournalThresholdRequiredExternalRefRule rule = new LenientJournalThresholdRequiredExternalRefRule("lenient journal threshold needs this field");
        LenientJournalThreshold item = LenientJournalThresholds.newLenientJournalThreshold("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
