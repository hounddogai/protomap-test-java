package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredScheduleMilestoneTest {
    @Test
    void startsInIdle() {
        TieredScheduleMilestone item = TieredScheduleMilestones.newTieredScheduleMilestone("code-215", "label-860");
        assertEquals(TieredScheduleMilestoneStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        TieredScheduleMilestone item = TieredScheduleMilestones.newTieredScheduleMilestone("code-215", "label-860");
        try {
            item.moveTo(TieredScheduleMilestoneStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredScheduleMilestoneStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TieredScheduleMilestone item = TieredScheduleMilestones.newTieredScheduleMilestone("code-215", "label-860");
        item.setStatus(TieredScheduleMilestoneStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredScheduleMilestoneStatus.IDLE), "move");
    }
}
