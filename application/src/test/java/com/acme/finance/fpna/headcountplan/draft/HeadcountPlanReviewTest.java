package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanReviewTest {
    @Test
    void startsInDraft() {
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("code-653", "title-439");
        assertEquals(HeadcountPlanReviewStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("code-653", "title-439");
        try {
            item.moveTo(HeadcountPlanReviewStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanReviewStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("code-653", "title-439");
        item.setStatus(HeadcountPlanReviewStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanReviewStatus.DRAFT), "move");
    }
}
