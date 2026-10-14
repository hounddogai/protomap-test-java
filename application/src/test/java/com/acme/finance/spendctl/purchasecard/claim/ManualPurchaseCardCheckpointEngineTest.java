package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPurchaseCardCheckpointEngine engine = ManualPurchaseCardCheckpointEngines.defaultManualPurchaseCardCheckpointEngine();
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("code-267", "title-897");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
