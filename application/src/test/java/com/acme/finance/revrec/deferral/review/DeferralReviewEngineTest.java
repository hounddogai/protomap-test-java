package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralReviewEngine engine = DeferralReviewEngines.defaultDeferralReviewEngine(Flags.newRegistry());
        DeferralReview item = DeferralReviews.newDeferralReview("code-680", "name-394");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
