package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallReviewTest {
    @Test
    void startsInRequested() {
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("code-191", "title-586");
        assertEquals(CapitalCallReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("code-191", "title-586");
        try {
            item.moveTo(CapitalCallReviewStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallReviewStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("code-191", "title-586");
        item.setStatus(CapitalCallReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallReviewStatus.REQUESTED), "move");
    }
}
