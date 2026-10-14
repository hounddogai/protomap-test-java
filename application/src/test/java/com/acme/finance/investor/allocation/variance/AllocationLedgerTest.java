package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationLedgerTest {
    @Test
    void startsInProposed() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-177", "name-270");
        assertEquals(AllocationLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-177", "name-270");
        try {
            item.moveTo(AllocationLedgerStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationLedgerStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-177", "name-270");
        item.setStatus(AllocationLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationLedgerStatus.PROPOSED), "move");
    }
}
