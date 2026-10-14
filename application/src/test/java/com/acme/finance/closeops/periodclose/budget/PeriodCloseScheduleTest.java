package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseScheduleTest {
    @Test
    void startsInCreated() {
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("code-128", "name-812");
        assertEquals(PeriodCloseScheduleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("code-128", "name-812");
        try {
            item.moveTo(PeriodCloseScheduleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseScheduleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("code-128", "name-812");
        item.setStatus(PeriodCloseScheduleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseScheduleStatus.CREATED), "move");
    }
}
