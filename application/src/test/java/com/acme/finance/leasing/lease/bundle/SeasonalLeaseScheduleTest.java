package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLeaseScheduleTest {
    @Test
    void startsInPlanned() {
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("code-793", "label-373");
        assertEquals(SeasonalLeaseScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("code-793", "label-373");
        try {
            item.moveTo(SeasonalLeaseScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalLeaseScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalLeaseSchedule item = SeasonalLeaseSchedules.newSeasonalLeaseSchedule("code-793", "label-373");
        item.setStatus(SeasonalLeaseScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalLeaseScheduleStatus.PLANNED), "move");
    }
}
