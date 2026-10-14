package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleRequestTest {
    @Test
    void startsInNew() {
        PaymentScheduleRequest item = PaymentScheduleRequests.newPaymentScheduleRequest("code-84", "label-257");
        assertEquals(PaymentScheduleRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PaymentScheduleRequest item = PaymentScheduleRequests.newPaymentScheduleRequest("code-84", "label-257");
        try {
            item.moveTo(PaymentScheduleRequestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleRequestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PaymentScheduleRequest item = PaymentScheduleRequests.newPaymentScheduleRequest("code-84", "label-257");
        item.setStatus(PaymentScheduleRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleRequestStatus.NEW), "move");
    }
}
