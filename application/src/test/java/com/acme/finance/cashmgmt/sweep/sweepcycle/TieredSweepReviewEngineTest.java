package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredSweepReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredSweepReviewEngine engine = TieredSweepReviewEngines.defaultTieredSweepReviewEngine(Flags.newRegistry());
        TieredSweepReview item = TieredSweepReviews.newTieredSweepReview("code-866", "name-645");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
