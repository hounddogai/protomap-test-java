package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualJournalAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualJournalAdjustmentCodeLengthRule rule = new ManualJournalAdjustmentCodeLengthRule(16);
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
