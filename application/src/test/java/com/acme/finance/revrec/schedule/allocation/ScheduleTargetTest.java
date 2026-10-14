package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTargetTest {
    @Test
    void startsInPlanned() {
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("code-732", "name-735");
        assertEquals(ScheduleTargetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("code-732", "name-735");
        try {
            item.moveTo(ScheduleTargetStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleTargetStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("code-732", "name-735");
        item.setStatus(ScheduleTargetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleTargetStatus.PLANNED), "move");
    }
}
