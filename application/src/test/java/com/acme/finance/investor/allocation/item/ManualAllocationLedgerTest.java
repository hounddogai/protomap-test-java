package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAllocationLedgerTest {
    @Test
    void startsInProposed() {
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("code-817", "title-733");
        assertEquals(ManualAllocationLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("code-817", "title-733");
        try {
            item.moveTo(ManualAllocationLedgerStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAllocationLedgerStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("code-817", "title-733");
        item.setStatus(ManualAllocationLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAllocationLedgerStatus.PROPOSED), "move");
    }
}
