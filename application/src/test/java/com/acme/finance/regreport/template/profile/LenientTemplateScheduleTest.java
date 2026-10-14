package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTemplateScheduleTest {
    @Test
    void startsInProposed() {
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("code-907", "title-125");
        assertEquals(LenientTemplateScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("code-907", "title-125");
        try {
            item.moveTo(LenientTemplateScheduleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientTemplateScheduleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("code-907", "title-125");
        item.setStatus(LenientTemplateScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientTemplateScheduleStatus.PROPOSED), "move");
    }
}
