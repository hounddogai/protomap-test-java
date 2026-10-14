package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNexusLedgerTest {
    @Test
    void startsInIdle() {
        FallbackNexusLedger item = FallbackNexusLedgers.newFallbackNexusLedger("code-43", "label-473");
        assertEquals(FallbackNexusLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FallbackNexusLedger item = FallbackNexusLedgers.newFallbackNexusLedger("code-43", "label-473");
        try {
            item.moveTo(FallbackNexusLedgerStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackNexusLedgerStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackNexusLedger item = FallbackNexusLedgers.newFallbackNexusLedger("code-43", "label-473");
        item.setStatus(FallbackNexusLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackNexusLedgerStatus.IDLE), "move");
    }
}
