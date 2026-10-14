package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleItemTest {
    @Test
    void startsInPlanned() {
        ScheduleItem item = ScheduleItems.newScheduleItem("code-306", "title-86");
        assertEquals(ScheduleItemStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduleItem item = ScheduleItems.newScheduleItem("code-306", "title-86");
        try {
            item.moveTo(ScheduleItemStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleItemStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduleItem item = ScheduleItems.newScheduleItem("code-306", "title-86");
        item.setStatus(ScheduleItemStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleItemStatus.PLANNED), "move");
    }
}
