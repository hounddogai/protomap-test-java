package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleScoreTest {
    @Test
    void startsInDraft() {
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("code-844", "title-500");
        assertEquals(PaymentScheduleScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("code-844", "title-500");
        try {
            item.moveTo(PaymentScheduleScoreStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleScoreStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("code-844", "title-500");
        item.setStatus(PaymentScheduleScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleScoreStatus.DRAFT), "move");
    }
}
