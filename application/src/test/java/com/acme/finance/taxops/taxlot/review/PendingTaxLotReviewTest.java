package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotReviewTest {
    @Test
    void startsInProposed() {
        PendingTaxLotReview item = PendingTaxLotReviews.newPendingTaxLotReview("code-706", "name-82");
        assertEquals(PendingTaxLotReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingTaxLotReview item = PendingTaxLotReviews.newPendingTaxLotReview("code-706", "name-82");
        try {
            item.moveTo(PendingTaxLotReviewStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTaxLotReviewStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingTaxLotReview item = PendingTaxLotReviews.newPendingTaxLotReview("code-706", "name-82");
        item.setStatus(PendingTaxLotReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTaxLotReviewStatus.PROPOSED), "move");
    }
}
