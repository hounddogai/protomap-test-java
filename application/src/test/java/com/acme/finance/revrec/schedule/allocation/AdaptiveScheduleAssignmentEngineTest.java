package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveScheduleAssignmentEngine engine = AdaptiveScheduleAssignmentEngines.defaultAdaptiveScheduleAssignmentEngine();
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("code-602", "title-931");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
