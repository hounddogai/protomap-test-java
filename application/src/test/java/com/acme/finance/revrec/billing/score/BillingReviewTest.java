package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingReviewTest {
    @Test
    void startsInRequested() {
        BillingReview item = BillingReviews.newBillingReview("code-476", "label-897");
        assertEquals(BillingReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BillingReview item = BillingReviews.newBillingReview("code-476", "label-897");
        try {
            item.moveTo(BillingReviewStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingReviewStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingReview item = BillingReviews.newBillingReview("code-476", "label-897");
        item.setStatus(BillingReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingReviewStatus.REQUESTED), "move");
    }
}
