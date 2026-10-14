package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualReviewTest {
    @Test
    void startsInCreated() {
        AccrualReview item = AccrualReviews.newAccrualReview("code-304", "title-3");
        assertEquals(AccrualReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AccrualReview item = AccrualReviews.newAccrualReview("code-304", "title-3");
        try {
            item.moveTo(AccrualReviewStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualReviewStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AccrualReview item = AccrualReviews.newAccrualReview("code-304", "title-3");
        item.setStatus(AccrualReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualReviewStatus.CREATED), "move");
    }
}
