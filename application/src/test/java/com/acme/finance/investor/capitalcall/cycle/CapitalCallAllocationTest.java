package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAllocationTest {
    @Test
    void startsInIdle() {
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("code-978", "label-33");
        assertEquals(CapitalCallAllocationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("code-978", "label-33");
        try {
            item.moveTo(CapitalCallAllocationStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallAllocationStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("code-978", "label-33");
        item.setStatus(CapitalCallAllocationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallAllocationStatus.IDLE), "move");
    }
}
