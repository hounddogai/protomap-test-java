package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFilingScheduleTest {
    @Test
    void startsInPlanned() {
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("code-923", "name-725");
        assertEquals(FallbackFilingScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("code-923", "name-725");
        try {
            item.moveTo(FallbackFilingScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackFilingScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("code-923", "name-725");
        item.setStatus(FallbackFilingScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackFilingScheduleStatus.PLANNED), "move");
    }
}
