package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionScheduleTest {
    @Test
    void startsInPlanned() {
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("code-975", "name-669");
        assertEquals(DistributionScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("code-975", "name-669");
        try {
            item.moveTo(DistributionScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("code-975", "name-669");
        item.setStatus(DistributionScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionScheduleStatus.PLANNED), "move");
    }
}
