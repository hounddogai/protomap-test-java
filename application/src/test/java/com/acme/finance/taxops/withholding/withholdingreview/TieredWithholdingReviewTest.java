package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredWithholdingReviewTest {
    @Test
    void startsInCreated() {
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("code-850", "name-645");
        assertEquals(TieredWithholdingReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("code-850", "name-645");
        try {
            item.moveTo(TieredWithholdingReviewStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredWithholdingReviewStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("code-850", "name-645");
        item.setStatus(TieredWithholdingReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredWithholdingReviewStatus.CREATED), "move");
    }
}
