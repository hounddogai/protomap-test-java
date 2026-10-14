package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleCycleTest {
    @Test
    void startsInProposed() {
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("code-274", "title-519");
        assertEquals(PaymentScheduleCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("code-274", "title-519");
        try {
            item.moveTo(PaymentScheduleCycleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleCycleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("code-274", "title-519");
        item.setStatus(PaymentScheduleCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleCycleStatus.PROPOSED), "move");
    }
}
