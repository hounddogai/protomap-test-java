package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SchedulePreferenceTest {
    @Test
    void startsInPlanned() {
        SchedulePreference item = SchedulePreferences.newSchedulePreference("code-65", "title-399");
        assertEquals(SchedulePreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        SchedulePreference item = SchedulePreferences.newSchedulePreference("code-65", "title-399");
        try {
            item.moveTo(SchedulePreferenceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SchedulePreferenceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SchedulePreference item = SchedulePreferences.newSchedulePreference("code-65", "title-399");
        item.setStatus(SchedulePreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SchedulePreferenceStatus.PLANNED), "move");
    }
}
