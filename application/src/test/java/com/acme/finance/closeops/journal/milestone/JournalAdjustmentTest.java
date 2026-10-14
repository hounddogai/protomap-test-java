package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAdjustmentTest {
    @Test
    void startsInOpen() {
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("code-752", "label-893");
        assertEquals(JournalAdjustmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("code-752", "label-893");
        try {
            item.moveTo(JournalAdjustmentStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalAdjustmentStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("code-752", "label-893");
        item.setStatus(JournalAdjustmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalAdjustmentStatus.OPEN), "move");
    }
}
