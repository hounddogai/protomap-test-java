package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavReviewTest {
    @Test
    void startsInDraft() {
        NavReview item = NavReviews.newNavReview("code-197", "name-175");
        assertEquals(NavReviewStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        NavReview item = NavReviews.newNavReview("code-197", "name-175");
        try {
            item.moveTo(NavReviewStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavReviewStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        NavReview item = NavReviews.newNavReview("code-197", "name-175");
        item.setStatus(NavReviewStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavReviewStatus.DRAFT), "move");
    }
}
