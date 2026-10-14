package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveNavReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveNavReviewEngine engine = AdaptiveNavReviewEngines.defaultAdaptiveNavReviewEngine(Flags.newRegistry());
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("code-780", "label-361");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
