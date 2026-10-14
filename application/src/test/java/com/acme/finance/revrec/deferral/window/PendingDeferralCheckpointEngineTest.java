package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDeferralCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingDeferralCheckpointEngine engine = PendingDeferralCheckpointEngines.defaultPendingDeferralCheckpointEngine();
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("code-464", "name-30");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
