package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnEntryTest {
    @Test
    void startsInDraft() {
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("code-750", "title-90");
        assertEquals(LegacyStatutoryReturnEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("code-750", "title-90");
        try {
            item.moveTo(LegacyStatutoryReturnEntryStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyStatutoryReturnEntryStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LegacyStatutoryReturnEntry item = LegacyStatutoryReturnEntries.newLegacyStatutoryReturnEntry("code-750", "title-90");
        item.setStatus(LegacyStatutoryReturnEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyStatutoryReturnEntryStatus.DRAFT), "move");
    }
}
