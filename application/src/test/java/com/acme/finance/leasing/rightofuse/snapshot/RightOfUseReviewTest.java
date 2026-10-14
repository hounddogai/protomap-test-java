package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseReviewTest {
    @Test
    void startsInOpen() {
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("code-471", "title-261");
        assertEquals(RightOfUseReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("code-471", "title-261");
        try {
            item.moveTo(RightOfUseReviewStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseReviewStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("code-471", "title-261");
        item.setStatus(RightOfUseReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseReviewStatus.OPEN), "move");
    }
}
