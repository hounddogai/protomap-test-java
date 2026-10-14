package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationReviewTest {
    @Test
    void startsInRequested() {
        AllocationReview item = AllocationReviews.newAllocationReview("code-458", "title-916");
        assertEquals(AllocationReviewStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AllocationReview item = AllocationReviews.newAllocationReview("code-458", "title-916");
        try {
            item.moveTo(AllocationReviewStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationReviewStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationReview item = AllocationReviews.newAllocationReview("code-458", "title-916");
        item.setStatus(AllocationReviewStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationReviewStatus.REQUESTED), "move");
    }
}
