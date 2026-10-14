package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleDraftTest {
    @Test
    void startsInDraft() {
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("code-423", "title-514");
        assertEquals(PaymentScheduleDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("code-423", "title-514");
        try {
            item.moveTo(PaymentScheduleDraftStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleDraftStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("code-423", "title-514");
        item.setStatus(PaymentScheduleDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleDraftStatus.DRAFT), "move");
    }
}
