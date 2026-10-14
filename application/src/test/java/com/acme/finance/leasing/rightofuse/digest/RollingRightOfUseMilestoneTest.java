package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneTest {
    @Test
    void startsInRequested() {
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("code-985", "label-481");
        assertEquals(RollingRightOfUseMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("code-985", "label-481");
        try {
            item.moveTo(RollingRightOfUseMilestoneStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRightOfUseMilestoneStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("code-985", "label-481");
        item.setStatus(RollingRightOfUseMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRightOfUseMilestoneStatus.REQUESTED), "move");
    }
}
