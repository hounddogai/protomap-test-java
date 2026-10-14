package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleClaimTest {
    @Test
    void startsInPlanned() {
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("code-159", "title-61");
        assertEquals(PaymentScheduleClaimStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("code-159", "title-61");
        try {
            item.moveTo(PaymentScheduleClaimStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleClaimStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("code-159", "title-61");
        item.setStatus(PaymentScheduleClaimStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleClaimStatus.PLANNED), "move");
    }
}
