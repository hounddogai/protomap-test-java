package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewTest {
    @Test
    void startsInNew() {
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("code-551", "label-915");
        assertEquals(TieredApprovalChainReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("code-551", "label-915");
        try {
            item.moveTo(TieredApprovalChainReviewStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredApprovalChainReviewStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("code-551", "label-915");
        item.setStatus(TieredApprovalChainReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredApprovalChainReviewStatus.NEW), "move");
    }
}
