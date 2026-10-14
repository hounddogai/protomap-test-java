package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseScheduleTest {
    @Test
    void startsInNew() {
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("code-250", "label-611");
        assertEquals(GlobalLeaseScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("code-250", "label-611");
        try {
            item.moveTo(GlobalLeaseScheduleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLeaseScheduleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("code-250", "label-611");
        item.setStatus(GlobalLeaseScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLeaseScheduleStatus.NEW), "move");
    }
}
