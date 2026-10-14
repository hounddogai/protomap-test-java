package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolEntryTest {
    @Test
    void startsInNew() {
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("code-288", "label-890");
        assertEquals(LegacyPoolEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("code-288", "label-890");
        try {
            item.moveTo(LegacyPoolEntryStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyPoolEntryStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("code-288", "label-890");
        item.setStatus(LegacyPoolEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyPoolEntryStatus.NEW), "move");
    }
}
