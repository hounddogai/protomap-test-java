package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPaymentScheduleRequestTest {
    @Test
    void startsInRequested() {
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("code-919", "title-801");
        assertEquals(PendingPaymentScheduleRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("code-919", "title-801");
        try {
            item.moveTo(PendingPaymentScheduleRequestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPaymentScheduleRequestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingPaymentScheduleRequest item = PendingPaymentScheduleRequests.newPendingPaymentScheduleRequest("code-919", "title-801");
        item.setStatus(PendingPaymentScheduleRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPaymentScheduleRequestStatus.REQUESTED), "move");
    }
}
