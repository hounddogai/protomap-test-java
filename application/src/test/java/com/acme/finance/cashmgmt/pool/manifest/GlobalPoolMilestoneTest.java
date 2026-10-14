package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPoolMilestoneTest {
    @Test
    void startsInIdle() {
        GlobalPoolMilestone item = GlobalPoolMilestones.newGlobalPoolMilestone("code-276", "label-139");
        assertEquals(GlobalPoolMilestoneStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        GlobalPoolMilestone item = GlobalPoolMilestones.newGlobalPoolMilestone("code-276", "label-139");
        try {
            item.moveTo(GlobalPoolMilestoneStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPoolMilestoneStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalPoolMilestone item = GlobalPoolMilestones.newGlobalPoolMilestone("code-276", "label-139");
        item.setStatus(GlobalPoolMilestoneStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPoolMilestoneStatus.IDLE), "move");
    }
}
