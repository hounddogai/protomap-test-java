package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualScheduleTest {
    @Test
    void startsInDraft() {
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("code-264", "title-113");
        assertEquals(AccrualScheduleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("code-264", "title-113");
        try {
            item.moveTo(AccrualScheduleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualScheduleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("code-264", "title-113");
        item.setStatus(AccrualScheduleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualScheduleStatus.DRAFT), "move");
    }
}
