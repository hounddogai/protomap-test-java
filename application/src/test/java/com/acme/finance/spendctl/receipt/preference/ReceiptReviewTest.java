package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptReviewTest {
    @Test
    void startsInRequested() {
        ReceiptReview item = ReceiptReviews.newReceiptReview("code-214", "title-340");
        assertEquals(ReceiptReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReceiptReview item = ReceiptReviews.newReceiptReview("code-214", "title-340");
        try {
            item.moveTo(ReceiptReviewStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptReviewStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptReview item = ReceiptReviews.newReceiptReview("code-214", "title-340");
        item.setStatus(ReceiptReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptReviewStatus.REQUESTED), "move");
    }
}
