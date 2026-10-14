package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateScheduleTest {
    @Test
    void startsInPlanned() {
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("code-466", "title-362");
        assertEquals(TemplateScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("code-466", "title-362");
        try {
            item.moveTo(TemplateScheduleStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateScheduleStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("code-466", "title-362");
        item.setStatus(TemplateScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateScheduleStatus.PLANNED), "move");
    }
}
