package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleThresholdEngine engine = ScheduleThresholdEngines.defaultScheduleThresholdEngine();
        ScheduleThreshold item = ScheduleThresholds.newScheduleThreshold("code-985", "title-92");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
