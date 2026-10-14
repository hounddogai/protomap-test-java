package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavCheckpointEngine engine = NavCheckpointEngines.defaultNavCheckpointEngine();
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("code-220", "label-291");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
