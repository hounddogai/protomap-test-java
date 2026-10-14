package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleLedgerTest {
    @Test
    void startsInCreated() {
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("code-824", "name-285");
        assertEquals(PaymentScheduleLedgerStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("code-824", "name-285");
        try {
            item.moveTo(PaymentScheduleLedgerStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleLedgerStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("code-824", "name-285");
        item.setStatus(PaymentScheduleLedgerStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleLedgerStatus.CREATED), "move");
    }
}
