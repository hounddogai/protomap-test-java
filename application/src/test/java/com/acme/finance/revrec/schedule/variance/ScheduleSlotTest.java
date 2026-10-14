package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSlotTest {
    @Test
    void startsInCreated() {
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("code-205", "name-870");
        assertEquals(ScheduleSlotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("code-205", "name-870");
        try {
            item.moveTo(ScheduleSlotStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleSlotStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("code-205", "name-870");
        item.setStatus(ScheduleSlotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleSlotStatus.CREATED), "move");
    }
}
