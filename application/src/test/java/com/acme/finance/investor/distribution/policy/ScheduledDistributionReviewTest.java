package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewTest {
    @Test
    void startsInOpen() {
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("code-230", "name-342");
        assertEquals(ScheduledDistributionReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("code-230", "name-342");
        try {
            item.moveTo(ScheduledDistributionReviewStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledDistributionReviewStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("code-230", "name-342");
        item.setStatus(ScheduledDistributionReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledDistributionReviewStatus.OPEN), "move");
    }
}
