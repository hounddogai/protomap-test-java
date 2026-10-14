package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualJournalAdjustmentTest {
    @Test
    void startsInNew() {
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("code-543", "name-666");
        assertEquals(ManualJournalAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("code-543", "name-666");
        try {
            item.moveTo(ManualJournalAdjustmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualJournalAdjustmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ManualJournalAdjustment item = ManualJournalAdjustments.newManualJournalAdjustment("code-543", "name-666");
        item.setStatus(ManualJournalAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualJournalAdjustmentStatus.NEW), "move");
    }
}
