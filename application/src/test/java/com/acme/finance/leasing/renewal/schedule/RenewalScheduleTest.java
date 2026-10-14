package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalScheduleTest {
    @Test
    void startsInDraft() {
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("code-760", "label-429");
        assertEquals(RenewalScheduleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("code-760", "label-429");
        try {
            item.moveTo(RenewalScheduleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalScheduleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("code-760", "label-429");
        item.setStatus(RenewalScheduleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalScheduleStatus.DRAFT), "move");
    }
}
