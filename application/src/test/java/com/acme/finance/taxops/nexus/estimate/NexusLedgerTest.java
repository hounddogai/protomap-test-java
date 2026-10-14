package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusLedgerTest {
    @Test
    void startsInPlanned() {
        NexusLedger item = NexusLedgers.newNexusLedger("code-22", "title-690");
        assertEquals(NexusLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        NexusLedger item = NexusLedgers.newNexusLedger("code-22", "title-690");
        try {
            item.moveTo(NexusLedgerStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusLedgerStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NexusLedger item = NexusLedgers.newNexusLedger("code-22", "title-690");
        item.setStatus(NexusLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusLedgerStatus.PLANNED), "move");
    }
}
