package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        JournalAssignmentTitleLengthRule rule = new JournalAssignmentTitleLengthRule(120);
        JournalAssignment item = JournalAssignments.newJournalAssignment("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
