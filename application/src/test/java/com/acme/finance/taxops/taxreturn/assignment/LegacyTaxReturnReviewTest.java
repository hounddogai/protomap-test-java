package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewTest {
    @Test
    void startsInOpen() {
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("code-137", "label-257");
        assertEquals(LegacyTaxReturnReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("code-137", "label-257");
        try {
            item.moveTo(LegacyTaxReturnReviewStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyTaxReturnReviewStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("code-137", "label-257");
        item.setStatus(LegacyTaxReturnReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyTaxReturnReviewStatus.OPEN), "move");
    }
}
