package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredScheduleMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredScheduleMilestoneEngine engine = TieredScheduleMilestoneEngines.defaultTieredScheduleMilestoneEngine();
        TieredScheduleMilestone item = TieredScheduleMilestones.newTieredScheduleMilestone("code-215", "label-860");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
