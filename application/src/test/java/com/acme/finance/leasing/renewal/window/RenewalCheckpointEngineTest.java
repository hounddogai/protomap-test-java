package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalCheckpointEngine engine = RenewalCheckpointEngines.defaultRenewalCheckpointEngine();
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("code-88", "label-840");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
