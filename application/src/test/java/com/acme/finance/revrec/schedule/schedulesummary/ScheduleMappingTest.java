package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleMappingTest {
    @Test
    void startsInNew() {
        ScheduleMapping item = ScheduleMappings.newScheduleMapping("code-343", "title-538");
        assertEquals(ScheduleMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ScheduleMapping item = ScheduleMappings.newScheduleMapping("code-343", "title-538");
        try {
            item.moveTo(ScheduleMappingStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleMappingStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduleMapping item = ScheduleMappings.newScheduleMapping("code-343", "title-538");
        item.setStatus(ScheduleMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleMappingStatus.NEW), "move");
    }
}
