package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingEntryTest {
    @Test
    void startsInNew() {
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("code-262", "label-327");
        assertEquals(RollingFilingEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("code-262", "label-327");
        try {
            item.moveTo(RollingFilingEntryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFilingEntryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("code-262", "label-327");
        item.setStatus(RollingFilingEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFilingEntryStatus.NEW), "move");
    }
}
