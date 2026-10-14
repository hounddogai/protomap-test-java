package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingScheduleTest {
    @Test
    void startsInPlanned() {
        FilingSchedule item = FilingSchedules.newFilingSchedule("code-21", "title-143");
        assertEquals(FilingScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FilingSchedule item = FilingSchedules.newFilingSchedule("code-21", "title-143");
        try {
            item.moveTo(FilingScheduleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingScheduleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FilingSchedule item = FilingSchedules.newFilingSchedule("code-21", "title-143");
        item.setStatus(FilingScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingScheduleStatus.PLANNED), "move");
    }
}
