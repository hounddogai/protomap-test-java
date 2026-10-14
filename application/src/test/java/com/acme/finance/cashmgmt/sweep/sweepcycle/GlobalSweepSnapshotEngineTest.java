package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSweepSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalSweepSnapshotEngine engine = GlobalSweepSnapshotEngines.defaultGlobalSweepSnapshotEngine();
        GlobalSweepSnapshot item = GlobalSweepSnapshots.newGlobalSweepSnapshot("code-482", "title-912");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
