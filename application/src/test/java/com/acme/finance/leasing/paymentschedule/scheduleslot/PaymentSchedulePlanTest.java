package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentSchedulePlanTest {
    @Test
    void startsInDraft() {
        PaymentSchedulePlan item = PaymentSchedulePlans.newPaymentSchedulePlan("code-192", "name-984");
        assertEquals(PaymentSchedulePlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PaymentSchedulePlan item = PaymentSchedulePlans.newPaymentSchedulePlan("code-192", "name-984");
        try {
            item.moveTo(PaymentSchedulePlanStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentSchedulePlanStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PaymentSchedulePlan item = PaymentSchedulePlans.newPaymentSchedulePlan("code-192", "name-984");
        item.setStatus(PaymentSchedulePlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentSchedulePlanStatus.DRAFT), "move");
    }
}
