package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAssignmentTest {
    @Test
    void startsInCreated() {
        JournalAssignment item = JournalAssignments.newJournalAssignment("code-682", "title-659");
        assertEquals(JournalAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        JournalAssignment item = JournalAssignments.newJournalAssignment("code-682", "title-659");
        try {
            item.moveTo(JournalAssignmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalAssignmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        JournalAssignment item = JournalAssignments.newJournalAssignment("code-682", "title-659");
        item.setStatus(JournalAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalAssignmentStatus.CREATED), "move");
    }
}
