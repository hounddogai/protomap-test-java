package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainReviewEngine engine = ApprovalChainReviewEngines.defaultApprovalChainReviewEngine(Flags.newRegistry());
        ApprovalChainReview item = ApprovalChainReviews.newApprovalChainReview("code-593", "title-300");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
