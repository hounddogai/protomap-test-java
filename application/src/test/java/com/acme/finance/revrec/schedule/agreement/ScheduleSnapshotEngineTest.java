package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleSnapshotEngine engine = ScheduleSnapshotEngines.defaultScheduleSnapshotEngine();
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("code-271", "name-209");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
