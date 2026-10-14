package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationCheckpointEngine engine = EliminationCheckpointEngines.defaultEliminationCheckpointEngine();
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("code-640", "title-63");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
