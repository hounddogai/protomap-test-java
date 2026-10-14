package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationScheduleTest {
    @Test
    void startsInRequested() {
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("code-416", "name-717");
        assertEquals(WeightedAllocationScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("code-416", "name-717");
        try {
            item.moveTo(WeightedAllocationScheduleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAllocationScheduleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("code-416", "name-717");
        item.setStatus(WeightedAllocationScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAllocationScheduleStatus.REQUESTED), "move");
    }
}
