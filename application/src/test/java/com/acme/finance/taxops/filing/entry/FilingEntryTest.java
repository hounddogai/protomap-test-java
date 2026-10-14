package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingEntryTest {
    @Test
    void startsInPlanned() {
        FilingEntry item = FilingEntries.newFilingEntry("code-375", "title-482");
        assertEquals(FilingEntryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        FilingEntry item = FilingEntries.newFilingEntry("code-375", "title-482");
        try {
            item.moveTo(FilingEntryStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingEntryStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FilingEntry item = FilingEntries.newFilingEntry("code-375", "title-482");
        item.setStatus(FilingEntryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingEntryStatus.PLANNED), "move");
    }
}
