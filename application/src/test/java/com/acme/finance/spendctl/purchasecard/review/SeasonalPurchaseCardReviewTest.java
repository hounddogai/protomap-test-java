package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardReviewTest {
    @Test
    void startsInIdle() {
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("code-551", "title-236");
        assertEquals(SeasonalPurchaseCardReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("code-551", "title-236");
        try {
            item.moveTo(SeasonalPurchaseCardReviewStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPurchaseCardReviewStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("code-551", "title-236");
        item.setStatus(SeasonalPurchaseCardReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPurchaseCardReviewStatus.IDLE), "move");
    }
}
