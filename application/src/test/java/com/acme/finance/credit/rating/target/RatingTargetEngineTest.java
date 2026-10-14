package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingTargetEngine engine = RatingTargetEngines.defaultRatingTargetEngine(Flags.newRegistry());
        RatingTarget item = RatingTargets.newRatingTarget("code-200", "label-991");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
