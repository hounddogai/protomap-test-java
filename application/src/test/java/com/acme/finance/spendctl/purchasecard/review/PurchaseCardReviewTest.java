package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardReviewTest {
    @Test
    void startsInNew() {
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("code-669", "name-962");
        assertEquals(PurchaseCardReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("code-669", "name-962");
        try {
            item.moveTo(PurchaseCardReviewStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardReviewStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("code-669", "name-962");
        item.setStatus(PurchaseCardReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardReviewStatus.NEW), "move");
    }
}
