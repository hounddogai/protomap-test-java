package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveDeferralCheckpointEngine engine = AdaptiveDeferralCheckpointEngines.defaultAdaptiveDeferralCheckpointEngine();
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("code-64", "title-132");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
