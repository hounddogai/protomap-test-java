package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleTest {
    @Test
    void startsInNew() {
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-512", "label-974");
        assertEquals(AllocationScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-512", "label-974");
        try {
            item.moveTo(AllocationScheduleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationScheduleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-512", "label-974");
        item.setStatus(AllocationScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationScheduleStatus.NEW), "move");
    }
}
