package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleItemTest {
    @Test
    void startsInRequested() {
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("code-323", "name-623");
        assertEquals(PaymentScheduleItemStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("code-323", "name-623");
        try {
            item.moveTo(PaymentScheduleItemStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleItemStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("code-323", "name-623");
        item.setStatus(PaymentScheduleItemStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleItemStatus.REQUESTED), "move");
    }
}
