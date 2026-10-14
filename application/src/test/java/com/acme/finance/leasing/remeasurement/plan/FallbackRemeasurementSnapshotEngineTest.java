package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackRemeasurementSnapshotEngine engine = FallbackRemeasurementSnapshotEngines.defaultFallbackRemeasurementSnapshotEngine();
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("code-103", "title-796");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
