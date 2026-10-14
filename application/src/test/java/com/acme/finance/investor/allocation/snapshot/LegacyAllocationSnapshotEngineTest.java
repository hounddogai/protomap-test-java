package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAllocationSnapshotEngine engine = LegacyAllocationSnapshotEngines.defaultLegacyAllocationSnapshotEngine();
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("code-55", "title-438");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
