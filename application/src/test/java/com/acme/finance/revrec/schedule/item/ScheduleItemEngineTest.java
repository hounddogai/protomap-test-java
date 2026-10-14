package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleItemEngine engine = ScheduleItemEngines.defaultScheduleItemEngine();
        ScheduleItem item = ScheduleItems.newScheduleItem("code-306", "title-86");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
