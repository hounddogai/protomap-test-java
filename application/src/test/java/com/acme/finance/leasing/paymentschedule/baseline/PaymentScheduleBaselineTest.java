package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleBaselineTest {
    @Test
    void startsInIdle() {
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("code-768", "name-347");
        assertEquals(PaymentScheduleBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("code-768", "name-347");
        try {
            item.moveTo(PaymentScheduleBaselineStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleBaselineStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("code-768", "name-347");
        item.setStatus(PaymentScheduleBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleBaselineStatus.IDLE), "move");
    }
}
