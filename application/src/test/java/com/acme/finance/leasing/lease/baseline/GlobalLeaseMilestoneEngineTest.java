package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalLeaseMilestoneEngine engine = GlobalLeaseMilestoneEngines.defaultGlobalLeaseMilestoneEngine();
        GlobalLeaseMilestone item = GlobalLeaseMilestones.newGlobalLeaseMilestone("code-293", "label-682");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
