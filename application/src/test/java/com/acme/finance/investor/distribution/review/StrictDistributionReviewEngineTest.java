package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictDistributionReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictDistributionReviewEngine engine = StrictDistributionReviewEngines.defaultStrictDistributionReviewEngine(Flags.newRegistry());
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("code-175", "label-992");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
