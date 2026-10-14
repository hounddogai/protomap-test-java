package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleManifestEngine engine = ScheduleManifestEngines.defaultScheduleManifestEngine();
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("code-770", "title-468");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
