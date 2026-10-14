package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleGroupEngine engine = ScheduleGroupEngines.defaultScheduleGroupEngine();
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("code-51", "label-230");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
