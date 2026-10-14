package com.acme.finance.leasing.paymentschedule.scheduleitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleRequestTest {
    @Test
    void startsInRequested() {
        BatchedPaymentScheduleRequest item = BatchedPaymentScheduleRequests.newBatchedPaymentScheduleRequest("code-522", "label-951");
        assertEquals(BatchedPaymentScheduleRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        BatchedPaymentScheduleRequest item = BatchedPaymentScheduleRequests.newBatchedPaymentScheduleRequest("code-522", "label-951");
        try {
            item.moveTo(BatchedPaymentScheduleRequestStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPaymentScheduleRequestStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedPaymentScheduleRequest item = BatchedPaymentScheduleRequests.newBatchedPaymentScheduleRequest("code-522", "label-951");
        item.setStatus(BatchedPaymentScheduleRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPaymentScheduleRequestStatus.REQUESTED), "move");
    }
}
