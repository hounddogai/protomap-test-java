package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainReviewTest {
    @Test
    void startsInNew() {
        ApprovalChainReview item = ApprovalChainReviews.newApprovalChainReview("code-593", "title-300");
        assertEquals(ApprovalChainReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ApprovalChainReview item = ApprovalChainReviews.newApprovalChainReview("code-593", "title-300");
        try {
            item.moveTo(ApprovalChainReviewStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainReviewStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainReview item = ApprovalChainReviews.newApprovalChainReview("code-593", "title-300");
        item.setStatus(ApprovalChainReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainReviewStatus.NEW), "move");
    }
}
