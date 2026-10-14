package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityReviewTest {
    @Test
    void startsInCreated() {
        LiquidityReview item = LiquidityReviews.newLiquidityReview("code-663", "name-569");
        assertEquals(LiquidityReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        LiquidityReview item = LiquidityReviews.newLiquidityReview("code-663", "name-569");
        try {
            item.moveTo(LiquidityReviewStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityReviewStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LiquidityReview item = LiquidityReviews.newLiquidityReview("code-663", "name-569");
        item.setStatus(LiquidityReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityReviewStatus.CREATED), "move");
    }
}
