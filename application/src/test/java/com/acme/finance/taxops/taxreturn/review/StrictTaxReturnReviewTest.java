package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnReviewTest {
    @Test
    void startsInDraft() {
        StrictTaxReturnReview item = StrictTaxReturnReviews.newStrictTaxReturnReview("code-781", "title-494");
        assertEquals(StrictTaxReturnReviewStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        StrictTaxReturnReview item = StrictTaxReturnReviews.newStrictTaxReturnReview("code-781", "title-494");
        try {
            item.moveTo(StrictTaxReturnReviewStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTaxReturnReviewStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictTaxReturnReview item = StrictTaxReturnReviews.newStrictTaxReturnReview("code-781", "title-494");
        item.setStatus(StrictTaxReturnReviewStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTaxReturnReviewStatus.DRAFT), "move");
    }
}
