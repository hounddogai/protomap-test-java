package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationTest {
    @Test
    void startsInIdle() {
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("code-549", "title-35");
        assertEquals(PendingRightOfUseAllocationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("code-549", "title-35");
        try {
            item.moveTo(PendingRightOfUseAllocationStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingRightOfUseAllocationStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("code-549", "title-35");
        item.setStatus(PendingRightOfUseAllocationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingRightOfUseAllocationStatus.IDLE), "move");
    }
}
