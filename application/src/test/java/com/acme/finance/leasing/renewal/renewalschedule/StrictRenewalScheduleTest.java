package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictRenewalScheduleTest {
    @Test
    void startsInIdle() {
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("code-372", "label-931");
        assertEquals(StrictRenewalScheduleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("code-372", "label-931");
        try {
            item.moveTo(StrictRenewalScheduleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictRenewalScheduleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("code-372", "label-931");
        item.setStatus(StrictRenewalScheduleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictRenewalScheduleStatus.IDLE), "move");
    }
}
