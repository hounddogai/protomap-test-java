package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRenewalReviewTest {
    @Test
    void startsInRequested() {
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("code-362", "name-541");
        assertEquals(PendingRenewalReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("code-362", "name-541");
        try {
            item.moveTo(PendingRenewalReviewStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingRenewalReviewStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("code-362", "name-541");
        item.setStatus(PendingRenewalReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingRenewalReviewStatus.REQUESTED), "move");
    }
}
