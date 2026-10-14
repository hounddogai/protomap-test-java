package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseRecordRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        PeriodCloseRecordRequiredNotesRule rule = new PeriodCloseRecordRequiredNotesRule("period close record needs a value");
        PeriodCloseRecord item = PeriodCloseRecords.newPeriodCloseRecord("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
