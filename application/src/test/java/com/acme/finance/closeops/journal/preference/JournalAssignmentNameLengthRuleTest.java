package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        JournalAssignmentNameLengthRule rule = new JournalAssignmentNameLengthRule(32);
        JournalAssignment item = JournalAssignments.newJournalAssignment("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
