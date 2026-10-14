package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStandalonePriceReviewTest {
    @Test
    void startsInProposed() {
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("code-341", "name-668");
        assertEquals(RollingStandalonePriceReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("code-341", "name-668");
        try {
            item.moveTo(RollingStandalonePriceReviewStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingStandalonePriceReviewStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("code-341", "name-668");
        item.setStatus(RollingStandalonePriceReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingStandalonePriceReviewStatus.PROPOSED), "move");
    }
}
