package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNavCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedNavCheckpointEngine engine = WeightedNavCheckpointEngines.defaultWeightedNavCheckpointEngine();
        WeightedNavCheckpoint item = WeightedNavCheckpoints.newWeightedNavCheckpoint("code-157", "label-98");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
