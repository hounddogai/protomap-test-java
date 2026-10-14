package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusReviewTest {
    @Test
    void startsInCreated() {
        NexusReview item = NexusReviews.newNexusReview("code-181", "name-346");
        assertEquals(NexusReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        NexusReview item = NexusReviews.newNexusReview("code-181", "name-346");
        try {
            item.moveTo(NexusReviewStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusReviewStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        NexusReview item = NexusReviews.newNexusReview("code-181", "name-346");
        item.setStatus(NexusReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusReviewStatus.CREATED), "move");
    }
}
