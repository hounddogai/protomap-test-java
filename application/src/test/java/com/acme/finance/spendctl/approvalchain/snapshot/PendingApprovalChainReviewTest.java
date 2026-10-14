package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingApprovalChainReviewTest {
    @Test
    void startsInProposed() {
        PendingApprovalChainReview item = PendingApprovalChainReviews.newPendingApprovalChainReview("code-81", "name-757");
        assertEquals(PendingApprovalChainReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingApprovalChainReview item = PendingApprovalChainReviews.newPendingApprovalChainReview("code-81", "name-757");
        try {
            item.moveTo(PendingApprovalChainReviewStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingApprovalChainReviewStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingApprovalChainReview item = PendingApprovalChainReviews.newPendingApprovalChainReview("code-81", "name-757");
        item.setStatus(PendingApprovalChainReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingApprovalChainReviewStatus.PROPOSED), "move");
    }
}
