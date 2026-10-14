package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleRollupTest {
    @Test
    void startsInPlanned() {
        PaymentScheduleRollup item = PaymentScheduleRollups.newPaymentScheduleRollup("code-700", "title-799");
        assertEquals(PaymentScheduleRollupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        PaymentScheduleRollup item = PaymentScheduleRollups.newPaymentScheduleRollup("code-700", "title-799");
        try {
            item.moveTo(PaymentScheduleRollupStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleRollupStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PaymentScheduleRollup item = PaymentScheduleRollups.newPaymentScheduleRollup("code-700", "title-799");
        item.setStatus(PaymentScheduleRollupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleRollupStatus.PLANNED), "move");
    }
}
