package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPaymentScheduleRequestTest {
    @Test
    void startsInPlanned() {
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("code-681", "label-271");
        assertEquals(StrictPaymentScheduleRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("code-681", "label-271");
        try {
            item.moveTo(StrictPaymentScheduleRequestStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPaymentScheduleRequestStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictPaymentScheduleRequest item = StrictPaymentScheduleRequests.newStrictPaymentScheduleRequest("code-681", "label-271");
        item.setStatus(StrictPaymentScheduleRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPaymentScheduleRequestStatus.PLANNED), "move");
    }
}
