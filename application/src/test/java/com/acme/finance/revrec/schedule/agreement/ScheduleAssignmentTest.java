package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleAssignmentTest {
    @Test
    void startsInOpen() {
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("code-200", "label-275");
        assertEquals(ScheduleAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("code-200", "label-275");
        try {
            item.moveTo(ScheduleAssignmentStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleAssignmentStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("code-200", "label-275");
        item.setStatus(ScheduleAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleAssignmentStatus.OPEN), "move");
    }
}
