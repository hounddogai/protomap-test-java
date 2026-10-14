package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleTest {
    @Test
    void startsInIdle() {
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("code-401", "label-613");
        assertEquals(StrictAllocationCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("code-401", "label-613");
        try {
            item.moveTo(StrictAllocationCycleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAllocationCycleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("code-401", "label-613");
        item.setStatus(StrictAllocationCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAllocationCycleStatus.IDLE), "move");
    }
}
