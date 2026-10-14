package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleBatchTest {
    @Test
    void startsInRequested() {
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("code-783", "name-762");
        assertEquals(PaymentScheduleBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("code-783", "name-762");
        try {
            item.moveTo(PaymentScheduleBatchStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleBatchStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PaymentScheduleBatch item = PaymentScheduleBatches.newPaymentScheduleBatch("code-783", "name-762");
        item.setStatus(PaymentScheduleBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleBatchStatus.REQUESTED), "move");
    }
}
