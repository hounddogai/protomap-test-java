package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingApprovalChainReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingApprovalChainReviewEngine engine = PendingApprovalChainReviewEngines.defaultPendingApprovalChainReviewEngine(Flags.newRegistry());
        PendingApprovalChainReview item = PendingApprovalChainReviews.newPendingApprovalChainReview("code-81", "name-757");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
