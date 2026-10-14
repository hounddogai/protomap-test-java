package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleWindowTest {
    @Test
    void startsInCreated() {
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("code-450", "title-464");
        assertEquals(ScheduleWindowStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("code-450", "title-464");
        try {
            item.moveTo(ScheduleWindowStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleWindowStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("code-450", "title-464");
        item.setStatus(ScheduleWindowStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleWindowStatus.CREATED), "move");
    }
}
