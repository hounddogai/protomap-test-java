package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleAssignmentTest {
    @Test
    void startsInNew() {
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("code-602", "title-931");
        assertEquals(AdaptiveScheduleAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("code-602", "title-931");
        try {
            item.moveTo(AdaptiveScheduleAssignmentStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveScheduleAssignmentStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("code-602", "title-931");
        item.setStatus(AdaptiveScheduleAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveScheduleAssignmentStatus.NEW), "move");
    }
}
