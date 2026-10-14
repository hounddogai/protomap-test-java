package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveEliminationCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveEliminationCheckpointEngine engine = AdaptiveEliminationCheckpointEngines.defaultAdaptiveEliminationCheckpointEngine();
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("code-734", "label-81");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
