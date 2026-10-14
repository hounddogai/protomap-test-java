package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationEntryTest {
    @Test
    void startsInOpen() {
        ReconciliationEntry item = ReconciliationEntries.newReconciliationEntry("code-916", "label-652");
        assertEquals(ReconciliationEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ReconciliationEntry item = ReconciliationEntries.newReconciliationEntry("code-916", "label-652");
        try {
            item.moveTo(ReconciliationEntryStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationEntryStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ReconciliationEntry item = ReconciliationEntries.newReconciliationEntry("code-916", "label-652");
        item.setStatus(ReconciliationEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationEntryStatus.OPEN), "move");
    }
}
