package com.acme.finance.leasing.paymentschedule.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSlotTest {
    @Test
    void startsInRequested() {
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("code-529", "name-743");
        assertEquals(PaymentScheduleSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("code-529", "name-743");
        try {
            item.moveTo(PaymentScheduleSlotStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleSlotStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PaymentScheduleSlot item = PaymentScheduleSlots.newPaymentScheduleSlot("code-529", "name-743");
        item.setStatus(PaymentScheduleSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleSlotStatus.REQUESTED), "move");
    }
}
