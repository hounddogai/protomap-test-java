package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleWindowTest {
    @Test
    void startsInPlanned() {
        PaymentScheduleWindow item = PaymentScheduleWindows.newPaymentScheduleWindow("code-381", "name-774");
        assertEquals(PaymentScheduleWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PaymentScheduleWindow item = PaymentScheduleWindows.newPaymentScheduleWindow("code-381", "name-774");
        try {
            item.moveTo(PaymentScheduleWindowStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleWindowStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PaymentScheduleWindow item = PaymentScheduleWindows.newPaymentScheduleWindow("code-381", "name-774");
        item.setStatus(PaymentScheduleWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleWindowStatus.PLANNED), "move");
    }
}
