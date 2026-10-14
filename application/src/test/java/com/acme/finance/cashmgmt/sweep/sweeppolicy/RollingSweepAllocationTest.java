package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSweepAllocationTest {
    @Test
    void startsInDraft() {
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("code-186", "title-618");
        assertEquals(RollingSweepAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("code-186", "title-618");
        try {
            item.moveTo(RollingSweepAllocationStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingSweepAllocationStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("code-186", "title-618");
        item.setStatus(RollingSweepAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingSweepAllocationStatus.DRAFT), "move");
    }
}
