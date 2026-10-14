package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReviewTest {
    @Test
    void startsInPlanned() {
        WithholdingReview item = WithholdingReviews.newWithholdingReview("code-368", "label-130");
        assertEquals(WithholdingReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        WithholdingReview item = WithholdingReviews.newWithholdingReview("code-368", "label-130");
        try {
            item.moveTo(WithholdingReviewStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingReviewStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WithholdingReview item = WithholdingReviews.newWithholdingReview("code-368", "label-130");
        item.setStatus(WithholdingReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingReviewStatus.PLANNED), "move");
    }
}
