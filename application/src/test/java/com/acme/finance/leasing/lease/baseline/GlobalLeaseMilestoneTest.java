package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneTest {
    @Test
    void startsInRequested() {
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("code-293", "label-682");
        assertEquals(GlobalLeaseMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("code-293", "label-682");
        try {
            item.moveTo(GlobalLeaseMilestoneStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLeaseMilestoneStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("code-293", "label-682");
        item.setStatus(GlobalLeaseMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLeaseMilestoneStatus.REQUESTED), "move");
    }
}
