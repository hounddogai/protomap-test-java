package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalAssignmentCodeLengthRule rule = new JournalAssignmentCodeLengthRule(3600);
        JournalAssignment item = JournalAssignments.newJournalAssignment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
