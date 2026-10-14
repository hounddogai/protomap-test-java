package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLimitBreachMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingLimitBreachMilestoneEngine engine = RollingLimitBreachMilestoneEngines.defaultRollingLimitBreachMilestoneEngine();
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("code-682", "title-558");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
