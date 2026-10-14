package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnMilestoneEngine engine = StatutoryReturnMilestoneEngines.defaultStatutoryReturnMilestoneEngine();
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("code-242", "name-587");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
