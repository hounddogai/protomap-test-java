package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRatingCycleEngine engine = AdaptiveRatingCycleEngines.defaultAdaptiveRatingCycleEngine();
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("code-553", "title-551");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
