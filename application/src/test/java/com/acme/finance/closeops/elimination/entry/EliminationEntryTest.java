package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationEntryTest {
    @Test
    void startsInRequested() {
        EliminationEntry item = EliminationEntries.newEliminationEntry("code-777", "name-295");
        assertEquals(EliminationEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        EliminationEntry item = EliminationEntries.newEliminationEntry("code-777", "name-295");
        try {
            item.moveTo(EliminationEntryStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationEntryStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        EliminationEntry item = EliminationEntries.newEliminationEntry("code-777", "name-295");
        item.setStatus(EliminationEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationEntryStatus.REQUESTED), "move");
    }
}
