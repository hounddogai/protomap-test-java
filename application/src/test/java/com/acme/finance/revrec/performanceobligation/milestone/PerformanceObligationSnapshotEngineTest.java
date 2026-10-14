package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationSnapshotEngine engine = PerformanceObligationSnapshotEngines.defaultPerformanceObligationSnapshotEngine();
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("code-236", "title-495");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
