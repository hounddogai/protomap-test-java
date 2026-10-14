package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneTest {
    @Test
    void startsInNew() {
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("code-350", "label-486");
        assertEquals(DefaultScheduleMilestoneStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("code-350", "label-486");
        try {
            item.moveTo(DefaultScheduleMilestoneStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultScheduleMilestoneStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("code-350", "label-486");
        item.setStatus(DefaultScheduleMilestoneStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultScheduleMilestoneStatus.NEW), "move");
    }
}
