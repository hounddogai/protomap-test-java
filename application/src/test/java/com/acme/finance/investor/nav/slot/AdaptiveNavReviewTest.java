package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNavReviewTest {
    @Test
    void startsInCreated() {
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("code-780", "label-361");
        assertEquals(AdaptiveNavReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("code-780", "label-361");
        try {
            item.moveTo(AdaptiveNavReviewStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveNavReviewStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("code-780", "label-361");
        item.setStatus(AdaptiveNavReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveNavReviewStatus.CREATED), "move");
    }
}
