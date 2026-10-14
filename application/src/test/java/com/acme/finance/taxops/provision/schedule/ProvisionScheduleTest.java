package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionScheduleTest {
    @Test
    void startsInProposed() {
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("code-646", "name-721");
        assertEquals(ProvisionScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("code-646", "name-721");
        try {
            item.moveTo(ProvisionScheduleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionScheduleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ProvisionSchedule item = ProvisionSchedules.newProvisionSchedule("code-646", "name-721");
        item.setStatus(ProvisionScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionScheduleStatus.PROPOSED), "move");
    }
}
