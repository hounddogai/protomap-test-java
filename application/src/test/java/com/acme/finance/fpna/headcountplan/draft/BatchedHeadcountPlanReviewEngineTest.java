package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedHeadcountPlanReviewEngine engine = BatchedHeadcountPlanReviewEngines.defaultBatchedHeadcountPlanReviewEngine(Flags.newRegistry());
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("code-497", "title-958");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
