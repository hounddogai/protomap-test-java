package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralReviewTest {
    @Test
    void startsInProposed() {
        DeferralReview item = DeferralReviews.newDeferralReview("code-680", "name-394");
        assertEquals(DeferralReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        DeferralReview item = DeferralReviews.newDeferralReview("code-680", "name-394");
        try {
            item.moveTo(DeferralReviewStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralReviewStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DeferralReview item = DeferralReviews.newDeferralReview("code-680", "name-394");
        item.setStatus(DeferralReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralReviewStatus.PROPOSED), "move");
    }
}
