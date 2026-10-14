package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalScheduleTest {
    @Test
    void startsInPlanned() {
        JournalSchedule item = JournalSchedules.newJournalSchedule("code-978", "label-548");
        assertEquals(JournalScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        JournalSchedule item = JournalSchedules.newJournalSchedule("code-978", "label-548");
        try {
            item.moveTo(JournalScheduleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalScheduleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        JournalSchedule item = JournalSchedules.newJournalSchedule("code-978", "label-548");
        item.setStatus(JournalScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalScheduleStatus.PLANNED), "move");
    }
}
