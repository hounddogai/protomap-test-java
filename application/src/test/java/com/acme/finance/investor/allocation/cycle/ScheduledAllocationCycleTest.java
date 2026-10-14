package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleTest {
    @Test
    void startsInDraft() {
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("code-703", "name-540");
        assertEquals(ScheduledAllocationCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("code-703", "name-540");
        try {
            item.moveTo(ScheduledAllocationCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledAllocationCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("code-703", "name-540");
        item.setStatus(ScheduledAllocationCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledAllocationCycleStatus.DRAFT), "move");
    }
}
