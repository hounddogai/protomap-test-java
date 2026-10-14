package com.acme.finance.cashmgmt.sweep.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepAllocationTest {
    @Test
    void startsInPlanned() {
        SweepAllocation item = SweepAllocations.newSweepAllocation("code-903", "title-890");
        assertEquals(SweepAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        SweepAllocation item = SweepAllocations.newSweepAllocation("code-903", "title-890");
        try {
            item.moveTo(SweepAllocationStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepAllocationStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SweepAllocation item = SweepAllocations.newSweepAllocation("code-903", "title-890");
        item.setStatus(SweepAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepAllocationStatus.PLANNED), "move");
    }
}
