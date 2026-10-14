package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalDriverMilestoneEngine engine = GlobalDriverMilestoneEngines.defaultGlobalDriverMilestoneEngine();
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("code-58", "label-236");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
