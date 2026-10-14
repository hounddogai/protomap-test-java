package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPolicyBreachReviewTest {
    @Test
    void startsInNew() {
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("code-104", "title-419");
        assertEquals(SeasonalPolicyBreachReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("code-104", "title-419");
        try {
            item.moveTo(SeasonalPolicyBreachReviewStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPolicyBreachReviewStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("code-104", "title-419");
        item.setStatus(SeasonalPolicyBreachReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPolicyBreachReviewStatus.NEW), "move");
    }
}
