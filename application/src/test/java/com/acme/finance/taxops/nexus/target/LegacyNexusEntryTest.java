package com.acme.finance.taxops.nexus.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNexusEntryTest {
    @Test
    void startsInIdle() {
        LegacyNexusEntry item = LegacyNexusEntries.newLegacyNexusEntry("code-73", "title-415");
        assertEquals(LegacyNexusEntryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LegacyNexusEntry item = LegacyNexusEntries.newLegacyNexusEntry("code-73", "title-415");
        try {
            item.moveTo(LegacyNexusEntryStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyNexusEntryStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyNexusEntry item = LegacyNexusEntries.newLegacyNexusEntry("code-73", "title-415");
        item.setStatus(LegacyNexusEntryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyNexusEntryStatus.IDLE), "move");
    }
}
