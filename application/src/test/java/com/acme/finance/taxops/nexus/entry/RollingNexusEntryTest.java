package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusEntryTest {
    @Test
    void startsInDraft() {
        RollingNexusEntry item = RollingNexusEntries.newRollingNexusEntry("code-69", "label-577");
        assertEquals(RollingNexusEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RollingNexusEntry item = RollingNexusEntries.newRollingNexusEntry("code-69", "label-577");
        try {
            item.moveTo(RollingNexusEntryStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingNexusEntryStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingNexusEntry item = RollingNexusEntries.newRollingNexusEntry("code-69", "label-577");
        item.setStatus(RollingNexusEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingNexusEntryStatus.DRAFT), "move");
    }
}
