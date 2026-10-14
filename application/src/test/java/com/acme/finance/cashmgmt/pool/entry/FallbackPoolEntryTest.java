package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolEntryTest {
    @Test
    void startsInOpen() {
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("code-161", "label-302");
        assertEquals(FallbackPoolEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("code-161", "label-302");
        try {
            item.moveTo(FallbackPoolEntryStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPoolEntryStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("code-161", "label-302");
        item.setStatus(FallbackPoolEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPoolEntryStatus.OPEN), "move");
    }
}
