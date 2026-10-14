package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SchedulePlanTest {
    @Test
    void startsInIdle() {
        SchedulePlan item = SchedulePlans.newSchedulePlan("code-103", "name-3");
        assertEquals(SchedulePlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        SchedulePlan item = SchedulePlans.newSchedulePlan("code-103", "name-3");
        try {
            item.moveTo(SchedulePlanStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SchedulePlanStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SchedulePlan item = SchedulePlans.newSchedulePlan("code-103", "name-3");
        item.setStatus(SchedulePlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SchedulePlanStatus.IDLE), "move");
    }
}
