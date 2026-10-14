package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLeaseScheduleTest {
    @Test
    void startsInRequested() {
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("code-2", "name-420");
        assertEquals(ScheduledLeaseScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("code-2", "name-420");
        try {
            item.moveTo(ScheduledLeaseScheduleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledLeaseScheduleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("code-2", "name-420");
        item.setStatus(ScheduledLeaseScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledLeaseScheduleStatus.REQUESTED), "move");
    }
}
