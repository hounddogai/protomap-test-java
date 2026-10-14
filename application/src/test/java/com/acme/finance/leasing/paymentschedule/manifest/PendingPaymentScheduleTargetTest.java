package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPaymentScheduleTargetTest {
    @Test
    void startsInPlanned() {
        PendingPaymentScheduleTarget item = PendingPaymentScheduleTargets.newPendingPaymentScheduleTarget("code-813", "name-126");
        assertEquals(PendingPaymentScheduleTargetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PendingPaymentScheduleTarget item = PendingPaymentScheduleTargets.newPendingPaymentScheduleTarget("code-813", "name-126");
        try {
            item.moveTo(PendingPaymentScheduleTargetStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPaymentScheduleTargetStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingPaymentScheduleTarget item = PendingPaymentScheduleTargets.newPendingPaymentScheduleTarget("code-813", "name-126");
        item.setStatus(PendingPaymentScheduleTargetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPaymentScheduleTargetStatus.PLANNED), "move");
    }
}
