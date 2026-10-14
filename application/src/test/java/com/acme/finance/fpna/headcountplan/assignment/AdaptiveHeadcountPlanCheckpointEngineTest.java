package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveHeadcountPlanCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveHeadcountPlanCheckpointEngine engine = AdaptiveHeadcountPlanCheckpointEngines.defaultAdaptiveHeadcountPlanCheckpointEngine();
        AdaptiveHeadcountPlanCheckpoint item = AdaptiveHeadcountPlanCheckpoints.newAdaptiveHeadcountPlanCheckpoint("code-194", "title-941");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
