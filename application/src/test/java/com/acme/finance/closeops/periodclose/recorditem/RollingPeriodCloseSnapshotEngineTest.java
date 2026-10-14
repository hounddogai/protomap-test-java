package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingPeriodCloseSnapshotEngine engine = RollingPeriodCloseSnapshotEngines.defaultRollingPeriodCloseSnapshotEngine();
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("code-765", "title-651");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
