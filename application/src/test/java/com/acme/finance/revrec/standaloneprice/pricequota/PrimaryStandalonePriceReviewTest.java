package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceReviewTest {
    @Test
    void startsInIdle() {
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("code-619", "label-163");
        assertEquals(PrimaryStandalonePriceReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("code-619", "label-163");
        try {
            item.moveTo(PrimaryStandalonePriceReviewStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryStandalonePriceReviewStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("code-619", "label-163");
        item.setStatus(PrimaryStandalonePriceReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryStandalonePriceReviewStatus.IDLE), "move");
    }
}
