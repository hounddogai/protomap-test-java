package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleEntryTest {
    @Test
    void startsInDraft() {
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("code-446", "title-692");
        assertEquals(ScheduleEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("code-446", "title-692");
        try {
            item.moveTo(ScheduleEntryStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleEntryStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("code-446", "title-692");
        item.setStatus(ScheduleEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleEntryStatus.DRAFT), "move");
    }
}
