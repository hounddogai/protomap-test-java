package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleOverrideTest {
    @Test
    void startsInNew() {
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("code-274", "label-574");
        assertEquals(ScheduleOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("code-274", "label-574");
        try {
            item.moveTo(ScheduleOverrideStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleOverrideStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("code-274", "label-574");
        item.setStatus(ScheduleOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleOverrideStatus.NEW), "move");
    }
}
