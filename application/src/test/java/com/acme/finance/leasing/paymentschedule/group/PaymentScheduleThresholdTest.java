package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdTest {
    @Test
    void startsInIdle() {
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("code-734", "title-849");
        assertEquals(PaymentScheduleThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("code-734", "title-849");
        try {
            item.moveTo(PaymentScheduleThresholdStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleThresholdStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("code-734", "title-849");
        item.setStatus(PaymentScheduleThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleThresholdStatus.IDLE), "move");
    }
}
