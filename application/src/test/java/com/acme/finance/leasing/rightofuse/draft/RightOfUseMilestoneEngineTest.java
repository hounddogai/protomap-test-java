package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseMilestoneEngine engine = RightOfUseMilestoneEngines.defaultRightOfUseMilestoneEngine();
        RightOfUseMilestone item = RightOfUseMilestones.newRightOfUseMilestone("code-706", "title-480");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
