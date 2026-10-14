package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewTest {
    @Test
    void startsInRequested() {
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("code-520", "label-135");
        assertEquals(PrimaryReceiptReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("code-520", "label-135");
        try {
            item.moveTo(PrimaryReceiptReviewStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryReceiptReviewStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("code-520", "label-135");
        item.setStatus(PrimaryReceiptReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryReceiptReviewStatus.REQUESTED), "move");
    }
}
