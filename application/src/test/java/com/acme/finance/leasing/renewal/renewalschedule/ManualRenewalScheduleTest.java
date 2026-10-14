package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRenewalScheduleTest {
    @Test
    void startsInRequested() {
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("code-122", "label-100");
        assertEquals(ManualRenewalScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("code-122", "label-100");
        try {
            item.moveTo(ManualRenewalScheduleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRenewalScheduleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("code-122", "label-100");
        item.setStatus(ManualRenewalScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRenewalScheduleStatus.REQUESTED), "move");
    }
}
