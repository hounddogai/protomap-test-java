package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationScheduleTest {
    @Test
    void startsInProposed() {
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-860", "label-326");
        assertEquals(AllocationScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-860", "label-326");
        try {
            item.moveTo(AllocationScheduleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationScheduleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-860", "label-326");
        item.setStatus(AllocationScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationScheduleStatus.PROPOSED), "move");
    }
}
