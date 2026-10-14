package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerTest {
    @Test
    void startsInOpen() {
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("code-940", "label-290");
        assertEquals(DefaultAllocationLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("code-940", "label-290");
        try {
            item.moveTo(DefaultAllocationLedgerStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultAllocationLedgerStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("code-940", "label-290");
        item.setStatus(DefaultAllocationLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultAllocationLedgerStatus.OPEN), "move");
    }
}
