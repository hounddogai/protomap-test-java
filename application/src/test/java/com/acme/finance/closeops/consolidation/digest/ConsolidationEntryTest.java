package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationEntryTest {
    @Test
    void startsInIdle() {
        ConsolidationEntry item = ConsolidationEntries.newConsolidationEntry("code-322", "title-821");
        assertEquals(ConsolidationEntryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ConsolidationEntry item = ConsolidationEntries.newConsolidationEntry("code-322", "title-821");
        try {
            item.moveTo(ConsolidationEntryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationEntryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ConsolidationEntry item = ConsolidationEntries.newConsolidationEntry("code-322", "title-821");
        item.setStatus(ConsolidationEntryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationEntryStatus.IDLE), "move");
    }
}
