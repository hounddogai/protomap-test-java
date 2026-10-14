package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationLedgerTest {
    @Test
    void startsInIdle() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-654", "title-91");
        assertEquals(AllocationLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-654", "title-91");
        try {
            item.moveTo(AllocationLedgerStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationLedgerStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-654", "title-91");
        item.setStatus(AllocationLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationLedgerStatus.IDLE), "move");
    }
}
