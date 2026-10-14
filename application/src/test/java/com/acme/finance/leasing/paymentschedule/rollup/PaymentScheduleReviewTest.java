package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleReviewTest {
    @Test
    void startsInPlanned() {
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("code-744", "title-649");
        assertEquals(PaymentScheduleReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("code-744", "title-649");
        try {
            item.moveTo(PaymentScheduleReviewStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleReviewStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PaymentScheduleReview item = PaymentScheduleReviews.newPaymentScheduleReview("code-744", "title-649");
        item.setStatus(PaymentScheduleReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleReviewStatus.PLANNED), "move");
    }
}
