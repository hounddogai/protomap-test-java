package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewTest {
    @Test
    void startsInOpen() {
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("code-159", "label-392");
        assertEquals(StandalonePriceReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("code-159", "label-392");
        try {
            item.moveTo(StandalonePriceReviewStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceReviewStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("code-159", "label-392");
        item.setStatus(StandalonePriceReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceReviewStatus.OPEN), "move");
    }
}
