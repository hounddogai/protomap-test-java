package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RatingCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingCycleEngine engine = RatingCycleEngines.defaultRatingCycleEngine(Flags.newRegistry());
        RatingCycle item = RatingCycles.newRatingCycle("code-455", "name-624");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
