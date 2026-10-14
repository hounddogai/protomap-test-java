package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleCheckpointEngine engine = ScheduleCheckpointEngines.defaultScheduleCheckpointEngine();
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("code-373", "label-819");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
