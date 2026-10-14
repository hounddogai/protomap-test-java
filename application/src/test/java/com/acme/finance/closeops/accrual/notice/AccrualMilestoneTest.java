package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualMilestoneTest {
    @Test
    void startsInRequested() {
        AccrualMilestone item = AccrualMilestones.newAccrualMilestone("code-807", "label-217");
        assertEquals(AccrualMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AccrualMilestone item = AccrualMilestones.newAccrualMilestone("code-807", "label-217");
        try {
            item.moveTo(AccrualMilestoneStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualMilestoneStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AccrualMilestone item = AccrualMilestones.newAccrualMilestone("code-807", "label-217");
        item.setStatus(AccrualMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualMilestoneStatus.REQUESTED), "move");
    }
}
