package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySchedulePreferenceTest {
    @Test
    void startsInDraft() {
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("code-879", "title-394");
        assertEquals(PrimarySchedulePreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("code-879", "title-394");
        try {
            item.moveTo(PrimarySchedulePreferenceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySchedulePreferenceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("code-879", "title-394");
        item.setStatus(PrimarySchedulePreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySchedulePreferenceStatus.DRAFT), "move");
    }
}
