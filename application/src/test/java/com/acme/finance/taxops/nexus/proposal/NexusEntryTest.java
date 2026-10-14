package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusEntryTest {
    @Test
    void startsInCreated() {
        NexusEntry item = NexusEntries.newNexusEntry("code-801", "label-55");
        assertEquals(NexusEntryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        NexusEntry item = NexusEntries.newNexusEntry("code-801", "label-55");
        try {
            item.moveTo(NexusEntryStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusEntryStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        NexusEntry item = NexusEntries.newNexusEntry("code-801", "label-55");
        item.setStatus(NexusEntryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusEntryStatus.CREATED), "move");
    }
}
