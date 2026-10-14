package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFilingEntryTest {
    @Test
    void startsInNew() {
        TieredFilingEntry item = TieredFilingEntries.newTieredFilingEntry("code-830", "title-706");
        assertEquals(TieredFilingEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TieredFilingEntry item = TieredFilingEntries.newTieredFilingEntry("code-830", "title-706");
        try {
            item.moveTo(TieredFilingEntryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredFilingEntryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredFilingEntry item = TieredFilingEntries.newTieredFilingEntry("code-830", "title-706");
        item.setStatus(TieredFilingEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredFilingEntryStatus.NEW), "move");
    }
}
