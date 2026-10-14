package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleAllocationTest {
    @Test
    void startsInProposed() {
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("code-725", "label-736");
        assertEquals(ScheduleAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("code-725", "label-736");
        try {
            item.moveTo(ScheduleAllocationStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleAllocationStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("code-725", "label-736");
        item.setStatus(ScheduleAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleAllocationStatus.PROPOSED), "move");
    }
}
