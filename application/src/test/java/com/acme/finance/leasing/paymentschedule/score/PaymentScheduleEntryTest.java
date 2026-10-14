package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleEntryTest {
    @Test
    void startsInNew() {
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("code-35", "name-29");
        assertEquals(PaymentScheduleEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("code-35", "name-29");
        try {
            item.moveTo(PaymentScheduleEntryStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleEntryStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("code-35", "name-29");
        item.setStatus(PaymentScheduleEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleEntryStatus.NEW), "move");
    }
}
