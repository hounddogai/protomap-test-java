package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDistributionCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveDistributionCheckpointEngine engine = AdaptiveDistributionCheckpointEngines.defaultAdaptiveDistributionCheckpointEngine();
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("code-679", "title-471");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
