package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardCheckpointEngine engine = PurchaseCardCheckpointEngines.defaultPurchaseCardCheckpointEngine();
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("code-492", "title-890");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
