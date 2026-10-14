package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideTest {
    @Test
    void startsInNew() {
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("code-343", "title-815");
        assertEquals(PaymentScheduleOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("code-343", "title-815");
        try {
            item.moveTo(PaymentScheduleOverrideStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleOverrideStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("code-343", "title-815");
        item.setStatus(PaymentScheduleOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleOverrideStatus.NEW), "move");
    }
}
