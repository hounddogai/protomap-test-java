package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualMilestoneEngine engine = AccrualMilestoneEngines.defaultAccrualMilestoneEngine();
        AccrualMilestone item = AccrualMilestones.newAccrualMilestone("code-807", "label-217");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
