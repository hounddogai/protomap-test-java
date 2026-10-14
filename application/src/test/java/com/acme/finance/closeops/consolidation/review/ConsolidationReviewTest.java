package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationReviewTest {
    @Test
    void startsInOpen() {
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("code-137", "name-968");
        assertEquals(ConsolidationReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("code-137", "name-968");
        try {
            item.moveTo(ConsolidationReviewStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationReviewStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("code-137", "name-968");
        item.setStatus(ConsolidationReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationReviewStatus.OPEN), "move");
    }
}
