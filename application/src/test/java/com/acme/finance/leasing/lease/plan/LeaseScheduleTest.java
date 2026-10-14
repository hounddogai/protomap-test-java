package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseScheduleTest {
    @Test
    void startsInProposed() {
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("code-610", "label-847");
        assertEquals(LeaseScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("code-610", "label-847");
        try {
            item.moveTo(LeaseScheduleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseScheduleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("code-610", "label-847");
        item.setStatus(LeaseScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseScheduleStatus.PROPOSED), "move");
    }
}
