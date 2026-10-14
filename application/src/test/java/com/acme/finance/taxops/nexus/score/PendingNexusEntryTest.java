package com.acme.finance.taxops.nexus.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingNexusEntryTest {
    @Test
    void startsInOpen() {
        PendingNexusEntry item = PendingNexusEntries.newPendingNexusEntry("code-515", "title-803");
        assertEquals(PendingNexusEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PendingNexusEntry item = PendingNexusEntries.newPendingNexusEntry("code-515", "title-803");
        try {
            item.moveTo(PendingNexusEntryStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingNexusEntryStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PendingNexusEntry item = PendingNexusEntries.newPendingNexusEntry("code-515", "title-803");
        item.setStatus(PendingNexusEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingNexusEntryStatus.OPEN), "move");
    }
}
